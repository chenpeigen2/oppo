package com.tencent.mm.opensdk.utils;

import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public abstract class d {
    public static final ThreadPoolExecutor H;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        H = new ThreadPoolExecutor(iAvailableProcessors + 1, (iAvailableProcessors * 2) + 1, 1L, TimeUnit.SECONDS, new LinkedBlockingDeque());
    }

    public static boolean b(String str) {
        return str == null || str.length() <= 0;
    }
}
