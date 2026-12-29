
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class StudentApi {

    static List<Student> students = new ArrayList<>();

    public static void main(String[] args) throws IOException {

        students.add(new Student(101, "John Smith",
                "john@example.com", 22));

        HttpServer server = HttpServer.create(
                new InetSocketAddress(8080), 0);

        server.createContext("/students", exchange -> {
            exchange.getResponseHeaders().set(
    "Access-Control-Allow-Origin", "*");

exchange.getResponseHeaders().set(
    "Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");

exchange.getResponseHeaders().set(
    "Access-Control-Allow-Headers", "Content-Type");

if (exchange.getRequestMethod().equals("OPTIONS")) {
    exchange.sendResponseHeaders(204, -1);
    exchange.close();
    return;
}

            String method = exchange.getRequestMethod();
            String response;
            int status = 200;

            if (method.equals("GET")) {
                StringBuilder json = new StringBuilder("[");
                for (int i = 0; i < students.size(); i++) {
                    Student s = students.get(i);
                    if (i > 0) json.append(",");
                    json.append("{\"studentId\":")
                        .append(s.getStudentId())
                        .append(",\"name\":\"").append(s.getName())
                        .append("\",\"email\":\"").append(s.getEmail())
                        .append("\",\"age\":").append(s.getAge())
                        .append("}");
                }
                json.append("]");
                response = json.toString();

            } else if (method.equals("POST")) {

                String body = new String(
                    exchange.getRequestBody().readAllBytes(),
                    StandardCharsets.UTF_8
                );

                try {
                    int id = Integer.parseInt(
                        body.split("\"studentId\"\\s*:\\s*")[1].split("[,}]")[0]);
                    String name = body.split("\"name\"\\s*:\\s*\"")[1].split("\"")[0];
                    String email = body.split("\"email\"\\s*:\\s*\"")[1].split("\"")[0];
                    int age = Integer.parseInt(
                        body.split("\"age\"\\s*:\\s*")[1].split("[,}]")[0]);

                    students.add(new Student(id, name, email, age));
                    response = "Student added successfully!";
                    status = 201;

                } catch (Exception e) {
                    response = "Invalid student JSON";
                    status = 400;
                }
                
                      } else if (method.equals("PUT")) {

                String body = new String(
                    exchange.getRequestBody().readAllBytes(),
                    StandardCharsets.UTF_8
                );

                try {
                    int id = Integer.parseInt(
                        body.split("\"studentId\"\\s*:\\s*")[1].split("[,}]")[0]);
                    String name = body.split("\"name\"\\s*:\\s*\"")[1].split("\"")[0];
                    String email = body.split("\"email\"\\s*:\\s*\"")[1].split("\"")[0];
                    int age = Integer.parseInt(
                        body.split("\"age\"\\s*:\\s*")[1].split("[,}]")[0]);

                    boolean found = false;

                    for (Student s : students) {
                        if (s.getStudentId() == id) {
                            s.setName(name);
                            s.setEmail(email);
                            s.setAge(age);
                            found = true;
                            break;
                        }
                    }

                    if (found) {
                        response = "Student updated successfully!";
                        status = 200;
                    } else {
                        response = "Student not found";
                        status = 404;
                    }

                } catch (Exception e) {
                    response = "Invalid student JSON";
                    status = 400;
                }

            } else if (method.equals("DELETE")) {

                String body = new String(
                    exchange.getRequestBody().readAllBytes(),
                    StandardCharsets.UTF_8
                );

                try {
                    int id = Integer.parseInt(
                        body.split("\"studentId\"\\s*:\\s*")[1].split("[,}]")[0]);

                    boolean found = false;

                    for (int i = 0; i < students.size(); i++) {
                        if (students.get(i).getStudentId() == id) {
                            students.remove(i);
                            found = true;
                            break;
                        }
                    }

                    if (found) {
                        response = "Student deleted successfully!";
                        status = 200;
                    } else {
                        response = "Student not found";
                        status = 404;
                    }

                } catch (Exception e) {
                    response = "Invalid student JSON";
                    status = 400;
                }

           } else if (method.equals("PUT")) {
            String body = new String(
    exchange.getRequestBody().readAllBytes(),
    StandardCharsets.UTF_8
);

try {
    int id = Integer.parseInt(
        body.split("\"studentId\"\\s*:\\s*")[1].split("[,}]")[0]);
    String name = body.split("\"name\"\\s*:\\s*\"")[1].split("\"")[0];
    String email = body.split("\"email\"\\s*:\\s*\"")[1].split("\"")[0];
    int age = Integer.parseInt(
        body.split("\"age\"\\s*:\\s*")[1].split("[,}]")[0]);

    boolean found = false;

    for (Student s : students) {
        if (s.getStudentId() == id) {
            s.setName(name);
            s.setEmail(email);
            s.setAge(age);
            found = true;
            break;
        }
    }

    if (found) {
        response = "Student updated successfully!";
        status = 200;
    } else {
        response = "Student not found";
        status = 404;
    }

} catch (Exception e) {
    response = "Invalid student JSON";
    status = 400;
}
        } else if (method.equals("DELETE")) {

    String body = new String(
        exchange.getRequestBody().readAllBytes(),
        StandardCharsets.UTF_8
    );

    try {
        int id = Integer.parseInt(
            body.split("\"studentId\"\\s*:\\s*")[1].split("[,}]")[0]);

        boolean found = false;

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentId() == id) {
                students.remove(i);
                found = true;
                break;
            }
        }

        if (found) {
            response = "Student deleted successfully!";
            status = 200;
        } else {
            response = "Student not found";
            status = 404;
        }

    } catch (Exception e) {
        response = "Invalid student JSON";
        status = 400;
    }   
            } else {
                response = "Method not supported yet";
                status = 405;
            }

            exchange.getResponseHeaders().set(
                "Content-Type", "application/json; charset=UTF-8");

            byte[] bytes = response.getBytes(StandardCharsets.UTF_8);
            exchange.sendResponseHeaders(status, bytes.length);
            exchange.getResponseBody().write(bytes);
            exchange.close();
        });

        server.start();
        System.out.println("Student API running on port 8080");
    }
}
