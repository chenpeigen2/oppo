package com.tencent.mm.opensdk.utils;

import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;

/* loaded from: classes8.dex */
public abstract class c$a {
    public static Object a(int i, String str) {
        try {
            switch (i) {
                case 1:
                    return Integer.valueOf(str);
                case 2:
                    return Long.valueOf(str);
                case 3:
                    return str;
                case 4:
                    return Boolean.valueOf(str);
                case 5:
                    return Float.valueOf(str);
                case 6:
                    return Double.valueOf(str);
                default:
                    android.util.Log.e("MicroMsg.SDK.PluginProvider.Resolver", "unknown type");
                    return null;
            }
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("resolveObj exception:"), "MicroMsg.SDK.PluginProvider.Resolver");
            return null;
        }
    }
}
