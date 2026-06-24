<template>
  <view class="container">
    <view class="card" v-if="!finished">
      <text class="progress">{{ current + 1 }} / {{ questions.length }}</text>
      <text class="question">{{ curQuestion.title }}</text>
      <view class="options">
        <view class="option" v-for="(opt, idx) in curQuestion.options" :key="idx"
          :class="{ selected: selected === idx, correct: answered && idx === curQuestion.answer }"
          @click="select(idx)">
          <text>{{ ['A','B','C','D'][idx] }}. {{ opt }}</text>
        </view>
      </view>
      <button class="next-btn" :disabled="selected < 0" @click="next">
        {{ current < questions.length - 1 ? '下一题' : '完成' }}
      </button>
    </view>
    <view class="result-card" v-else>
      <text class="score-title">答题完成！</text>
      <text class="score">得分：{{ score }} / {{ questions.length }}</text>
      <text class="score-desc">{{ score === questions.length ? '满分！爱国学习标兵！' : '继续加油，不忘初心！' }}</text>
    </view>
  </view>
</template>

<script>
const defaultQuestions = [
  { title: '中国共产党成立于哪一年？', options: ['1919年', '1921年', '1927年', '1935年'], answer: 1 },
  { title: '南昌起义发生于哪一年？', options: ['1921年', '1925年', '1927年', '1928年'], answer: 2 },
  { title: '遵义会议的主要历史意义？', options: ['确立了毛泽东的领导地位', '制定了抗日方针', '宣布红军长征结束', '决定国共合作'], answer: 0 },
  { title: '中华人民共和国成立于？', options: ['1945年', '1948年', '1949年', '1950年'], answer: 2 },
  { title: '红军长征总里程约？', options: ['一万五千里', '两万里', '两万五千里', '三万里'], answer: 2 }
]

export default {
  data() {
    return {
      questions: defaultQuestions,
      current: 0,
      selected: -1,
      answered: false,
      score: 0,
      finished: false
    }
  },
  computed: {
    curQuestion() {
      return this.questions[this.current] || defaultQuestions[0]
    }
  },
  onLoad() {
    var self = this
    var config = require('../../utils/config.js')
    uni.request({
      url: config.API.PUBLIC_QUIZ_QUESTIONS,
      success: function(res) {
        var data = (res.data && res.data.data) || res.data
        if (data && Array.isArray(data) && data.length > 0) {
          self.questions = data.map(function(q) {
            return {
              title: q.question,
              options: [q.optionA, q.optionB, q.optionC, q.optionD].filter(Boolean),
              answer: ['A', 'B', 'C', 'D'].indexOf(q.answer)
            }
          })
        }
      }
    })
  },
  methods: {
    select(idx) {
      if (this.answered) return
      this.selected = idx
    },
    next() {
      this.answered = true
      if (this.selected === this.curQuestion.answer) this.score++
      var self = this
      setTimeout(function() {
        if (self.current < self.questions.length - 1) {
          self.current++
          self.selected = -1
          self.answered = false
        } else {
          self.finished = true
        }
      }, 600)
    }
  }
}
</script>

<style scoped>
.container { padding: 24rpx; }
.card { background: #fff; border-radius: 12rpx; padding: 32rpx; }
.progress { font-size: 24rpx; color: #999; }
.question { font-size: 34rpx; font-weight: bold; color: #333; margin: 24rpx 0; display: block; }
.options { margin-top: 16rpx; }
.option { padding: 24rpx; border: 2rpx solid #eee; border-radius: 12rpx; margin-bottom: 12rpx; font-size: 28rpx; }
.option.selected { border-color: #C62828; background: #FFEBEE; }
.option.correct { border-color: #4CAF50; background: #E8F5E9; }
.next-btn { margin-top: 24rpx; background: #C62828; color: #fff; border-radius: 48rpx; }
.result-card { background: #fff; border-radius: 12rpx; padding: 48rpx; text-align: center; }
.score-title { font-size: 36rpx; font-weight: bold; color: #C62828; }
.score { font-size: 48rpx; color: #333; margin-top: 24rpx; display: block; }
.score-desc { font-size: 28rpx; color: #666; margin-top: 16rpx; }
</style>
