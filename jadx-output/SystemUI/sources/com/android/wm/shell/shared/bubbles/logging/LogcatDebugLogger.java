package com.android.wm.shell.shared.bubbles.logging;

import android.text.TextUtils;
import android.util.Log;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class LogcatDebugLogger implements DebugLogger {
    public static final Companion Companion = new Companion(null);
    public static final String TAG = "Bubbles";

    @Override // com.android.wm.shell.shared.bubbles.logging.DebugLogger
    public void d(String str, Object[] objArr, String str2) {
        Log.d("Bubbles", TextUtils.formatSimple(str, Arrays.copyOf(objArr, objArr.length)));
    }

    @Override // com.android.wm.shell.shared.bubbles.logging.DebugLogger
    public void e(String str, Object[] objArr, String str2) {
        Log.e("Bubbles", TextUtils.formatSimple(str, Arrays.copyOf(objArr, objArr.length)));
    }

    @Override // com.android.wm.shell.shared.bubbles.logging.DebugLogger
    public void i(String str, Object[] objArr, String str2) {
        Log.i("Bubbles", TextUtils.formatSimple(str, Arrays.copyOf(objArr, objArr.length)));
    }

    @Override // com.android.wm.shell.shared.bubbles.logging.DebugLogger
    public void v(String str, Object[] objArr, String str2) {
        TextUtils.formatSimple(str, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // com.android.wm.shell.shared.bubbles.logging.DebugLogger
    public void w(String str, Object[] objArr, String str2) {
        Log.w("Bubbles", TextUtils.formatSimple(str, Arrays.copyOf(objArr, objArr.length)));
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
