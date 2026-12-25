package com.oplus.deviceplugin.sdk.utils;

import android.content.Context;
import android.text.SpannableStringBuilder;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.io.TextStreamsKt;
import kotlin.text.Charsets;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class StringExtKt {
    private static final String TAG = "StringExt";

    public static final String formatPercent(String str, Context context, int i) {
        String str2 = NumberFormat.getPercentInstance(Locale.getDefault()).format(0L);
        str2.getClass();
        return new SpannableStringBuilder().append((CharSequence) str).append((CharSequence) context.getString(i, str2.substring(str2.length() - 1))).toString();
    }

    public static final String loadFromAsset(String str, Context context) throws IOException {
        try {
            InputStream inputStreamOpen = context.getAssets().open(str);
            inputStreamOpen.getClass();
            InputStreamReader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
            String text = TextStreamsKt.readText(inputStreamReader);
            inputStreamReader.close();
            return text;
        } catch (Exception e) {
            PluginLog.INSTANCE.e(TAG, "loadFromAsset error: " + e);
            return null;
        }
    }
}
