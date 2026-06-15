package Backend.ResourceBookingSystem_Backend.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Backend.ResourceBookingSystem_Backend.model.Users;
import Backend.ResourceBookingSystem_Backend.repo.UserRepository;

@Service
public class UserService {

    @Autowired
    UserRepository UR;

    @Autowired
    JwtService Jwt;

    // =========================
    // SIGNUP
    // =========================
    public Map<String, Object> signup(Users U) {

        Map<String, Object> response = new HashMap<>();

        try {

            // CHECK EMAIL EXISTS
            boolean exists = UR.existsByEmail(U.getEmail());

            if (exists) {

                response.put("code", 409);

                response.put(
                        "message",
                        "Email already exists"
                );

                return response;
            }

            // DEFAULT ROLE & STATUS
            U.setRole(2);

            U.setStatus(1);

            // SAVE USER
            Users savedUser = UR.save(U);

            response.put("code", 200);

            response.put(
                    "message",
                    "User Registered Successfully"
            );

            response.put("data", savedUser);

        } catch (Exception e) {

            response.put("code", 500);

            response.put(
                    "message",
                    "Internal Server Error"
            );

            response.put(
                    "error",
                    e.getMessage()
            );
        }

        return response;
    }

    // =========================
    // SIGNIN
    // =========================
    public Map<String, Object> signin(
            Map<String, Object> data) {

        Map<String, Object> response =
                new HashMap<>();

        try {

            String email =
                    data.get("email")
                            .toString();

            String password =
                    data.get("password")
                            .toString();

            Users U =
                    UR.findByEmail(email);

            // USER NOT FOUND
            if (U == null) {

                response.put("code", 404);

                response.put(
                        "message",
                        "User Not Found"
                );

                return response;
            }

            // PASSWORD CHECK
            if (!U.getPassword().equals(password)) {

                response.put("code", 401);

                response.put(
                        "message",
                        "Invalid Password"
                );

                return response;
            }

            // GENERATE TOKEN
            String token =
                    Jwt.generateJWT(
                            email,
                            String.valueOf(
                                    U.getRole()
                            )
                    );

            response.put("code", 200);

            response.put(
                    "message",
                    "Login Successful"
            );

            response.put("token", token);

            response.put("user", U);

        } catch (Exception e) {

            response.put("code", 500);

            response.put(
                    "message",
                    "Internal Server Error"
            );

            response.put(
                    "error",
                    e.getMessage()
            );
        }

        return response;
    }

    // =========================
    // SAVE USER
    // =========================
    public Users saveUser(Users user) {

        return UR.save(user);
    }

    // =========================
    // GET ALL USERS
    // =========================
    public List<Users> getAllUsers() {

        return UR.findAll();
    }

    // =========================
    // GET USER BY ID
    // =========================
    public Map<String, Object> getUserById(Long id) {

        Map<String, Object> response =
                new HashMap<>();

        try {

            Users user =
                    UR.findById(id)
                            .orElse(null);

            if (user == null) {

                response.put("code", 404);

                response.put(
                        "message",
                        "User Not Found"
                );

            } else {

                response.put("code", 200);

                response.put("data", user);
            }

        } catch (Exception e) {

            response.put("code", 500);

            response.put(
                    "message",
                    e.getMessage()
            );
        }

        return response;
    }

    // =========================
    // DELETE USER
    // =========================
    public Map<String, Object> deleteUser(Long id) {

        Map<String, Object> response =
                new HashMap<>();

        try {

            Users user =
                    UR.findById(id)
                            .orElse(null);

            if (user == null) {

                response.put("code", 404);

                response.put(
                        "message",
                        "User Not Found"
                );

            } else {

                UR.deleteById(id);

                response.put("code", 200);

                response.put(
                        "message",
                        "User Deleted Successfully"
                );
            }

        } catch (Exception e) {

            response.put("code", 500);

            response.put(
                    "message",
                    e.getMessage()
            );
        }

        return response;
    }
}