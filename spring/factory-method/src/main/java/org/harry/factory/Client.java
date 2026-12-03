package org.harry.factory;

// 对于 client端 不需要关心具体的创建逻辑
public class Client {
    public static void main(String[] args) {
        // 但是需要关心对应的工厂是哪一个
        WeaponFactory factory = new GunFactory();
        Weapon weapon = factory.get();
        weapon.attack();

        WeaponFactory factory1 = new FighterFactory();
        Weapon weapon1 = factory1.get();
        weapon1.attack();

//        同理，当增加了新的 weapon 之后只需创建对应的 factory（DaggerFactory） 创建就可以了
//        WeaponFactory factory2 = new DaggerFactory();
//        Weapon weapon2 = factory2.get();
//        weapon2.attack();
    }
}

//
// 工厂方法模式的优点：
//     扩展性高，如果想增加一个产品，只要扩展一个工厂类就可以。（符合 OCP 开闭原则）
//     屏蔽产品的具体实现，调用者只关心产品的接口。（客户端不需要关注对象的具体创建细节，客户端和对象创建细节进行了职责分离。）
// 工厂方法模式的缺点：
//     每次增加一个产品时，都需要增加一个工厂类，会导致类爆炸问题。