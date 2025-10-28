package com.example.demo;

public class StaticExample {
    
    // static 변수 - 모든 객체가 공유
    private static int totalCount = 0;
    
    // 인스턴스 변수 - 각 객체마다 별도
    private int instanceCount = 0;
    
    // static 메서드
    public static void incrementTotal() {
        totalCount++;
        // instanceCount++; // 오류! static 메서드에서 인스턴스 변수 접근 불가
    }
    
    // 인스턴스 메서드
    public void incrementInstance() {
        instanceCount++;
        totalCount++; // 인스턴스 메서드에서 static 변수 접근 가능
    }
    
    // static 메서드
    public static int getTotalCount() {
        return totalCount;
    }
    
    // 인스턴스 메서드
    public int getInstanceCount() {
        return instanceCount;
    }
    
    public static void main(String[] args) {
        // static 메서드는 객체 생성 없이 호출 가능
        StaticExample.incrementTotal();
        System.out.println("Total Count: " + StaticExample.getTotalCount());
        
        // 인스턴스 메서드는 객체 생성 후 호출
        StaticExample obj1 = new StaticExample();
        StaticExample obj2 = new StaticExample();
        
        obj1.incrementInstance();
        obj2.incrementInstance();
        
        System.out.println("obj1 instance count: " + obj1.getInstanceCount());
        System.out.println("obj2 instance count: " + obj2.getInstanceCount());
        System.out.println("Total count: " + StaticExample.getTotalCount());
    }
}
