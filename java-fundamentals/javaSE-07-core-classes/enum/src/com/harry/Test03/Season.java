package com.harry.Test03;

public enum Season implements Eatable {
    SPRING {
        @Override
        public void eat() {
            System.out.println("春季吃苹果");
        }
    },
    SUMMER {
        @Override
        public void eat() {
            System.out.println("夏天吃西瓜");
        }
    },
    AUTUMN {
        @Override
        public void eat() {

        }
    },
    WINTER {
        @Override
        public void eat() {

        }
    };

//    @Override
//    public void eat() {
//
//    }
}
