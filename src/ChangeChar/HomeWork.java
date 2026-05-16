package ChangeChar;

import java.util.Scanner;

public class HomeWork {
    public static void main(String[] args) {
        //已知有一个升序的数组,要求插入一个元素，该数组顺序依然是升序。如：[10,12,45,90],添加23后，数组为[10,12,23,45,90]

        int[] arr1 = {10, 12, 45, 90};
        int[] arr2 = new int[arr1.length + 1];
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要插入的数字：");
        int num = sc.nextInt();
        if (num <= arr1[0]) {
            //当新增的元素小于数组的第一个元素，则插入第一个位置
            arr2[0] = num;
            for (int i = 0; i < arr1.length; i++) {
                arr2[i + 1] = arr1[i];
            }
        } else if (num >= arr1[arr1.length - 1]) {
            //当新增的元素大于数组的最后一个元素，则插入最后一个位置
            arr2[arr2.length - 1] = num;
            for (int i = 0; i < arr1.length; i++) {
                arr2[i] = arr1[i];
            }
        }else{
            //当新增的元素在数组中间，则插入中间位置
            int index = getIndex(arr1, num);
            arr2[index] = num;
            for (int i = 0; i < arr1.length; i++) {
                if (i < index) {
                    arr2[i] = arr1[i];
                } else {
                    arr2[i + 1] = arr1[i];
                }
            }
        }
        System.out.print("[");
        for (int i = 0; i < arr2.length; i++) {
            if (i == arr2.length - 1) {
                System.out.println(arr2[i] + "]");
            } else {
                System.out.print(arr2[i] + ",");
            }
        }


    }

    //写一个确定待插入元素的位置的方法
    public static int getIndex(int[] arr, int num) {
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            if (num >= arr[i] && num <= arr[i + 1]) {
                index = i + 1;
                return index;
            }
        }
        return -1;
    }
}
