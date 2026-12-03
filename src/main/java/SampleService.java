package com.example;

import java.io.FileInputStream;
import java.io.IOException;

public class SampleService {

    // 罠①: RESOURCE_LEAK（例外発生時にcloseが漏れる）
    public void readFileLeak(String path) throws IOException {
        FileInputStream fis = new FileInputStream(path);
        int data = fis.read();
        System.out.println("Data: " + data);
        fis.close();
    }

    // 罠②: FORWARD_NULL（nullチェックした直後に参照して落ちる）
    public void nullPointerIssue(String str) {
        if (str == null) {
            System.out.println("str is null");
        }
        int length = str.length(); 
        System.out.println("Length: " + length);
    }
}
