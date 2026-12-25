package androidx.compose.ui.text.platform.style;

import android.graphics.Paint;
import androidx.compose.ui.graphics.StrokeCap;
import androidx.compose.ui.graphics.StrokeJoin;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class DrawStyleSpan_androidKt {
    /* renamed from: toAndroidCap-BeK7IIE, reason: not valid java name */
    public static final Paint.Cap m4385toAndroidCapBeK7IIE(int i) {
        StrokeCap.Companion companion = StrokeCap.Companion;
        return i == companion.m3165getButtKaPHkGw() ? Paint.Cap.BUTT : i == companion.m3166getRoundKaPHkGw() ? Paint.Cap.ROUND : i == companion.m3167getSquareKaPHkGw() ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
    }

    /* renamed from: toAndroidJoin-Ww9F2mQ, reason: not valid java name */
    public static final Paint.Join m4386toAndroidJoinWw9F2mQ(int i) {
        StrokeJoin.Companion companion = StrokeJoin.Companion;
        return i == companion.m3170getMiterLxFBmk8() ? Paint.Join.MITER : i == companion.m3171getRoundLxFBmk8() ? Paint.Join.ROUND : i == companion.m3169getBevelLxFBmk8() ? Paint.Join.BEVEL : Paint.Join.MITER;
    }
}
