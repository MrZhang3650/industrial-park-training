package cn.cjxy.day11springbootdemo2.controller;

import cn.cjxy.day11springbootdemo2.domain.User;
import cn.cjxy.day11springbootdemo2.utils.R;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RequestMapping("/api/v1/users") // RESTful版本控制
@Controller
public class RequestController2 {
    private final AtomicLong counter = new AtomicLong();
    private List<User> users = new ArrayList<>();

    // 1. 创建用户 (POST)
    @PostMapping
    public R<User> createUser(@RequestBody User user) {
        user.setId(counter.incrementAndGet());
        users.add(user);
        return R.ok("用户创建成功", user);
    }

    // 2. 查询用户列表 (GET)
    @GetMapping
    public R<List<User>> getUsers() {
        return R.ok("查询成功", users);
    }

    // 3. 查询单个用户 (GET)
    @GetMapping("/{id}")
    public R<User> getUser(@PathVariable Long id) {
        User user = users.stream()
                .filter(u -> u.getId().equals(id))
                .findFirst()
                .orElse(null);
        if (user == null) {
            return R.fail(404, "用户不存在");
        }
        return R.ok("查询成功", user);
    }

    // 4. 更新用户 (PUT)
    @PutMapping("/{id}")
    public R<User> updateUser(@PathVariable Long id, @RequestBody User newUser) {
        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            if (user.getId().equals(id)) {
                users.set(i, newUser);
                return R.ok("用户更新成功", newUser);
            }
        }
        return R.fail(404, "用户不存在");
    }

    // 5. 删除用户 (DELETE)
    @DeleteMapping("/{id}")
    public R<Void> deleteUser(@PathVariable Long id) {
        boolean removed = users.removeIf(u -> u.getId().equals(id));
        if (!removed) {
            return R.fail(404, "用户不存在");
        }
        return R.ok("用户删除成功");
    }

}
