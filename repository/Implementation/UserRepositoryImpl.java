package HotelManagement.repository.Implementation;

import HotelManagement.domain.User;
import HotelManagement.repository.UserRepository;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class UserRepositoryImpl implements UserRepository {
    private Map<String,User> userMap=new ConcurrentHashMap<>();
    @Override
    public User save(User user) {
        userMap.put(user.getId(),user);
        return user;
    }

    @Override
    public Optional<User> findByUserId(String userId) {
        return Optional.ofNullable(userMap.get(userId));
    }
}
