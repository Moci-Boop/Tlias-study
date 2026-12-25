@RestController
@RequestMapping("/emp")
public class EmpController {

    @PostMapping
    public Result save(@RequestBody Emp emp) {
        // 新增员工
        return Result.success();
    }

    @PutMapping
    public Result update(@RequestBody Emp emp) {
        // 修改员工
        return Result.success();
    }

    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id) {
        // 删除员工
        return Result.success();
    }
}