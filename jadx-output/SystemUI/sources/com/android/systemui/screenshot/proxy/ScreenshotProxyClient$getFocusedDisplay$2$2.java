package com.android.systemui.screenshot.proxy;

import android.util.Log;
import java.util.function.BiConsumer;
import kotlin.Result;
import kotlin.coroutines.SafeContinuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotProxyClient$getFocusedDisplay$2$2 implements BiConsumer {
    public /* synthetic */ SafeContinuation $k;
    public final /* synthetic */ int $r8$classId;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Integer num = (Integer) obj;
                Throwable th = (Throwable) obj2;
                if (th != null) {
                    Log.wtf("SystemUiProxy", "getFocusedDisplay", th);
                }
                this.$k.resumeWith(Result.m10817constructorimpl(Integer.valueOf(num != null ? num.intValue() : 0)));
                break;
            default:
                Boolean bool = (Boolean) obj;
                Throwable th2 = (Throwable) obj2;
                if (th2 != null) {
                    Log.wtf("SystemUiProxy", "isNotificationShadeExpanded", th2);
                }
                this.$k.resumeWith(Result.m10817constructorimpl(Boolean.valueOf(bool != null ? bool.booleanValue() : false)));
                break;
        }
    }
}
