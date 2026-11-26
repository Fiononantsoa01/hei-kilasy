package hei.school;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.sql.Timestamp;
import java.time.Duration;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Grades export for the registrar's office (opened in Excel, semicolon separator).
 */
@RestController
public class CsvExport {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping("/exports/grades.csv")
    public ResponseEntity<String> export() {
        List<Map<String, Object>> rows = jdbcTemplate.queryForList(
                "SELECT st.reference, st.full_name, st.email, st.cohort, "
                        + "e.title, e.deadline, s.submitted_at, s.raw_points, e.max_points "
                        + "FROM submission s "
                        + "JOIN student st ON st.id = s.student_id "
                        + "JOIN exercise e ON e.id = s.exercise_id "
                        + "ORDER BY st.full_name, e.deadline");
        StringBuilder csv = new StringBuilder();
        csv.append("reference;etudiant;email;promotion;exercice;echeance;soumis_le;en_retard;note_sur_20\n");
        for (Map<String, Object> row : rows) {
            String note = "";
            boolean late = false;

            LocalDateTime deadline = ((Timestamp) row.get("deadline")).toLocalDateTime();
            LocalDateTime submittedAt = ((Timestamp) row.get("submitted_at")).toLocalDateTime();

            Duration lateDelay = Duration.between(deadline, submittedAt);
            long lateDays = 0;

            if (!lateDelay.isNegative() && !lateDelay.isZero()) {
                lateDays = lateDelay.toDays();

                if (!lateDelay.minusDays(lateDays).isZero()) {
                    lateDays++;
                }
            }

            late = lateDays > 0;

            if (row.get("raw_points") != null) {
                double raw = ((BigDecimal) row.get("raw_points")).doubleValue();
                double max = ((BigDecimal) row.get("max_points")).doubleValue();

                double rawGrade = (raw / max) * 20;
                double penalty = Math.min(lateDays * 0.10, 0.50);

                double grade = Math.max(0, rawGrade * (1 - penalty));
                grade = Math.round(grade * 10) / 10.0;

                note = String.valueOf(grade).replace('.', ',');
            }
            csv.append(late ? "oui" : "non").append(';')
                    .append(row.get("full_name")).append(';')
                    .append(row.get("email")).append(';')
                    .append(row.get("cohort")).append(';')
                    .append(row.get("title")).append(';')
                    .append(row.get("deadline")).append(';')
                    .append(row.get("submitted_at")).append(';')
                    .append(Boolean.TRUE.equals(row.get("late")) ? "oui" : "non").append(';')
                    .append(note).append('\n');
        }

        return ResponseEntity.ok()
                .header("Content-Type", "text/csv; charset=UTF-8")
                .header("Content-Disposition", "attachment; filename=\"notes-kilasy.csv\"")
                .body(csv.toString());
    }
}
