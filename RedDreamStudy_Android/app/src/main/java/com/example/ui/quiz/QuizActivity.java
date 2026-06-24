package com.example.ui.quiz;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.R;

import java.util.ArrayList;
import java.util.List;

public class QuizActivity extends AppCompatActivity {
    private TextView tvProgress, tvQuestion, tvResult;
    private Button btnOption1, btnOption2, btnOption3, btnOption4;
    private Button btnRestart;
    private LinearLayout layoutQuiz, layoutResult;

    private List<Question> questions;
    private int currentIndex = 0;
    private int score = 0;
    private boolean answered = false;
    private Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        tvProgress = findViewById(R.id.tvProgress);
        tvQuestion = findViewById(R.id.tvQuestion);
        btnOption1 = findViewById(R.id.btnOption1);
        btnOption2 = findViewById(R.id.btnOption2);
        btnOption3 = findViewById(R.id.btnOption3);
        btnOption4 = findViewById(R.id.btnOption4);
        tvResult = findViewById(R.id.tvResult);
        btnRestart = findViewById(R.id.btnRestart);
        layoutQuiz = findViewById(R.id.layoutQuiz);
        layoutResult = findViewById(R.id.layoutResult);

        View.OnClickListener optionListener = v -> {
            if (answered) return;
            answered = true;
            Button clicked = (Button) v;
            int selectedIndex = Integer.parseInt(clicked.getTag().toString());
            Question q = questions.get(currentIndex);

            if (selectedIndex == q.correctIndex) {
                score++;
                clicked.setBackgroundColor(Color.parseColor("#4CAF50"));
                Toast.makeText(this, "回答正确！", Toast.LENGTH_SHORT).show();
            } else {
                clicked.setBackgroundColor(Color.parseColor("#F44336"));
                // Highlight correct answer
                Button correctBtn = getButtonByIndex(q.correctIndex);
                correctBtn.setBackgroundColor(Color.parseColor("#4CAF50"));
                Toast.makeText(this, "回答错误，正确答案是 " + (char)('A' + q.correctIndex), Toast.LENGTH_SHORT).show();
            }

            // Disable all buttons
            setButtonsEnabled(false);

            // Auto advance after 1 second
            handler.postDelayed(() -> {
                currentIndex++;
                if (currentIndex < questions.size()) {
                    showQuestion();
                } else {
                    showResult();
                }
            }, 1000);
        };

        btnOption1.setTag("0"); btnOption1.setOnClickListener(optionListener);
        btnOption2.setTag("1"); btnOption2.setOnClickListener(optionListener);
        btnOption3.setTag("2"); btnOption3.setOnClickListener(optionListener);
        btnOption4.setTag("3"); btnOption4.setOnClickListener(optionListener);

        btnRestart.setOnClickListener(v -> restartQuiz());

        initQuestions();
        showQuestion();
    }

    private void initQuestions() {
        questions = new ArrayList<>();
        questions.add(new Question("中国共产党成立于哪一年？",
                new String[]{"1920年", "1921年", "1922年", "1923年"}, 1));
        questions.add(new Question("红军长征开始于哪一年？",
                new String[]{"1933年", "1934年", "1935年", "1936年"}, 1));
        questions.add(new Question("遵义会议召开于哪一年？",
                new String[]{"1933年", "1934年", "1935年", "1936年"}, 2));
        questions.add(new Question("中华人民共和国成立于哪一年？",
                new String[]{"1948年", "1949年", "1950年", "1951年"}, 1));
        questions.add(new Question("井冈山革命根据地创建于哪一年？",
                new String[]{"1926年", "1927年", "1928年", "1929年"}, 1));
        questions.add(new Question("'星星之火，可以燎原'是谁提出的？",
                new String[]{"周恩来", "朱德", "毛泽东", "刘少奇"}, 2));
        questions.add(new Question("中共一大最初在哪里召开？",
                new String[]{"北京", "上海", "广州", "武汉"}, 1));
        questions.add(new Question("抗日战争全面爆发是哪一年？",
                new String[]{"1935年", "1936年", "1937年", "1938年"}, 2));
        questions.add(new Question("新中国的第一部宪法颁布于哪一年？",
                new String[]{"1952年", "1953年", "1954年", "1955年"}, 2));
        questions.add(new Question("改革开放始于哪一年？",
                new String[]{"1976年", "1977年", "1978年", "1979年"}, 2));
    }

    private void showQuestion() {
        answered = false;
        Question q = questions.get(currentIndex);
        tvProgress.setText("第 " + (currentIndex + 1) + " / " + questions.size() + " 题");
        tvQuestion.setText(q.question);
        btnOption1.setText("A. " + q.options[0]);
        btnOption2.setText("B. " + q.options[1]);
        btnOption3.setText("C. " + q.options[2]);
        btnOption4.setText("D. " + q.options[3]);

        // Reset button colors
        int defaultColor = Color.parseColor("#D32F2F");
        btnOption1.setBackgroundColor(defaultColor);
        btnOption2.setBackgroundColor(defaultColor);
        btnOption3.setBackgroundColor(defaultColor);
        btnOption4.setBackgroundColor(defaultColor);
        setButtonsEnabled(true);

        layoutQuiz.setVisibility(View.VISIBLE);
        layoutResult.setVisibility(View.GONE);
    }

    private void showResult() {
        layoutQuiz.setVisibility(View.GONE);
        layoutResult.setVisibility(View.VISIBLE);
        int total = questions.size();
        String msg = total + "题答对" + score + "题，得分" + (score * 10) + "分";
        tvResult.setText(msg);
    }

    private void restartQuiz() {
        currentIndex = 0;
        score = 0;
        showQuestion();
    }

    private void setButtonsEnabled(boolean enabled) {
        btnOption1.setEnabled(enabled);
        btnOption2.setEnabled(enabled);
        btnOption3.setEnabled(enabled);
        btnOption4.setEnabled(enabled);
    }

    private Button getButtonByIndex(int index) {
        switch (index) {
            case 0: return btnOption1;
            case 1: return btnOption2;
            case 2: return btnOption3;
            case 3: return btnOption4;
            default: return btnOption1;
        }
    }

    static class Question {
        String question;
        String[] options;
        int correctIndex;

        Question(String question, String[] options, int correctIndex) {
            this.question = question;
            this.options = options;
            this.correctIndex = correctIndex;
        }
    }
}
