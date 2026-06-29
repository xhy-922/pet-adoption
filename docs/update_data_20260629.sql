-- ============================================
-- 宠物数据更新记录
-- 日期：2026-06-29
-- 说明：根据需求修改了部分宠物信息
-- ============================================

USE pet_adoption;

-- 1. id=3 金毛 → 名字改成 蒜皮
UPDATE pet SET name = '蒜皮' WHERE id = 3;

-- 2. id=7 和 id=12 → 品种改为 奶牛猫
UPDATE pet SET breed = '奶牛猫' WHERE id IN (7, 12);

-- 3. id=8 和 id=10 → 品种改为 中华田园犬
UPDATE pet SET breed = '中华田园犬' WHERE id IN (8, 10);

-- 4. id=15 → 品种改为 边牧，名字改为 小鼠
UPDATE pet SET breed = '边牧', name = '小鼠' WHERE id = 15;

-- 5. id=16 → 品种改为 简州猫
UPDATE pet SET breed = '简州猫' WHERE id = 16;

-- 6. id=22 → 品种改为 白猫
UPDATE pet SET breed = '白猫' WHERE id = 22;

-- 验证修改结果
SELECT id, name, breed FROM pet WHERE id IN (3, 7, 8, 10, 12, 15, 16, 22);

-- 7. id=17 黑豹 → 名字改成 小虎
UPDATE pet SET name = '小虎' WHERE id = 17;

-- 8. id=19 铁蛋 → 名字改成 冬冬，品种改为 五黑犬
UPDATE pet SET breed = '五黑犬', name = '冬冬' WHERE id = 19;