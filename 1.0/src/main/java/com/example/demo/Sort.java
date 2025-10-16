package com.example.demo;

public class Sort {
    //冒泡排序
    public static int[] bubbleSort(int arr[]){
        int length = arr.length;
        for (int i = 0; i < length; i++) {
            boolean change = false;
            //每次将最大值放到最右边
            for (int j = 0; j < length - 1 - i; j++) {
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    //本次循环是否发生了交换
                    change = true;
                }
                if(change){
                    break;
                }
            }
        }
        return arr;
    }
    //快速排序
    public static void quickSort(int[] arr,int low ,int high){
        if(low < high){
            int pi = partition(arr,low,high);

            quickSort(arr,low,pi - 1);
            quickSort(arr,pi + 1,high);
        }
    }

    public static int partition(int[] arr,int low ,int high){
        int pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if(arr[j] < pivot){
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    //归并排序
    public static void mergeSort(int[] arr,int left ,int right){
        if(left < right){
            int mid = left + (right - left) / 2;
            mergeSort(arr,left,mid);
            mergeSort(arr,mid + 1, right);

            merge(arr,left,mid,right);
        }
    }

    private static void merge(int[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < L.length; i++) {
            L[i] = arr[left + i];
        }
        for (int i = 0; i < R.length; i++) {
            R[i] = arr[mid + i + 1];
        }

        int i = 0,j=0;
        int k = left;
        while (i< n1 && j < n2){
            if(L[i] <= R[j]){
                arr[k] = L[i];
                i++;
            }else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        while (i< n1){
            arr[k] = L[i];
            i++;
            k++;
        }
        while (j<n2){
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    //插入排序
    public static int[] insertSort(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            int current = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > current){
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = current;
        }
        return arr;
    }

    //希尔排序
    public static int[] shellSort(int[] arr){
         int n = arr.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < arr.length; i++) {
                int current = arr[i];
                int j = i;
                while (j >= gap && arr[j - gap] > current){
                    arr[j] = arr[j - gap];
                    j = j - gap;
                }
                arr[j] = current;
            }
        }
        return arr;
    }

    //选择排序

    //堆排序

    //计数排序

    //桶排序

    //基数排序

    //鸽巢排序

    //鸡尾酒排序

    public static void main(String[] args) {
        int[] arr = {9,7,10,5,8};
        printArray(arr);
//        mergeSort(arr,0,arr.length - 1);
        shellSort(arr);
        System.out.println("++++");
        printArray(arr);
    }

    public static void printArray(int[] array){
        for (int i : array) {
            System.out.println(i);
        }
    }
}
