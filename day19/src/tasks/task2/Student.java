package tasks.task2;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

public class Student {
    private static final BigDecimal PASS_SCORE = BigDecimal.valueOf(60);
    private static final BigDecimal INCREASE_RATE = new BigDecimal("1.10");

    private final String name;
    private final Map<String, BigDecimal> scores = new LinkedHashMap<>();

    public Student(String name, int chinese, int math, int english, int geography) {
        this.name = name;
        scores.put("语文", BigDecimal.valueOf(chinese));
        scores.put("数学", BigDecimal.valueOf(math));
        scores.put("英语", BigDecimal.valueOf(english));
        scores.put("地理", BigDecimal.valueOf(geography));
    }

    public String getName() {
        return name;
    }

    public BigDecimal getScore(String subject) {
        BigDecimal score = scores.get(subject);
        if (score == null) {
            throw new IllegalArgumentException("未知学科 " + subject);
        }
        return score;
    }

    public BigDecimal getTotalScore() {
        BigDecimal total = BigDecimal.ZERO;
        for (BigDecimal score : scores.values()) {
            total = total.add(score);
        }
        return total;
    }

    public double getAverageScore() {
        return getTotalScore().doubleValue() / scores.size();
    }

    public boolean hasFailedSubject() {
        for (BigDecimal score : scores.values()) {
            if (score.compareTo(PASS_SCORE) < 0) {
                return true;
            }
        }
        return false;
    }

    public void raiseFailingScores() {
        for (Map.Entry<String, BigDecimal> entry : scores.entrySet()) {
            BigDecimal score = entry.getValue();
            if (score.compareTo(PASS_SCORE) < 0) {
                entry.setValue(score.multiply(INCREASE_RATE));
            }
        }
    }
}