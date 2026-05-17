public enum Season {
    // 枚举常量后面可以跟参数，调用对应的构造方法
    SPRING("春天",1)
    SUMMER("夏天",2)
    AUTUMN("秋天",3)
    WINTER("冬天",4)

    //成员变量
    private String name;
    private int code;

    //构造方法（默认private）
    Season(String name,int code) {
        this.name = name;
        this.code = code;
    }
    //定义方法
    public String getName(){
        return name;
    }
    public int getCode(){
        return code;
    }
    //使用
    Season s = Season.spring
    System.out.println(s.getName());//输出：春天
    System.out.println(s.getCode());//输出：1


    public enum season{
        SPRING,SUMMER,AUTUMN,WINTER
    }
    //使用
    Season = Season.SPRING;
    System.out.println(s);//输出：SPRING
    }

}

