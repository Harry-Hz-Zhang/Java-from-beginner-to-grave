package org.harry.simple;

public class WeaponFactory {
    /**
     * 根据不同的武器类型生产武器
     * @param weaponType 武器类型
     * @return 武器对象
     */
    public static weapon get(String weaponType){ // 一般传入的就是字符串
        if (weaponType == null || weaponType.trim().length() == 0) {
            return null;
        }
        weapon w = null;
        if ("TANK".equals(weaponType)) {
            w = new tank();
        } else if ("FIGHTER".equals(weaponType)) {
            w = new fighter();
        } else if ("DAGGER".equals(weaponType)) {
            w = new dagger();
        } else {
            throw new RuntimeException("不支持该武器！");
        }
        return w;
    }
}

// 简单工厂模式的优点：
//    客户端程序不需要关心对象的创建细节，需要哪个对象时，只需要向工厂索要即可，初步实现了责任的分离。
//    客户端只负责“消费”，工厂负责“生产”。
//    生产和消费分离。

// 简单工厂模式的缺点：
//    缺点1：工厂类集中了所有产品的创造逻辑，形成一个无所不知的全能类，有人把它叫做上帝类。
//          显然工厂类非常关键，不能出问题，一旦出问题，整个系统瘫痪。
//    缺点2：不符合 OCP 开闭原则，在进行系统扩展时，需要修改工厂类。