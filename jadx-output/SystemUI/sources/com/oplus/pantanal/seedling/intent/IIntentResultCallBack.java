package com.oplus.pantanal.seedling.intent;

import com.oplus.channel.client.utils.LogUtil;
import kotlin.Deprecated;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public interface IIntentResultCallBack {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String TAG = "IIntentResultCallBack";
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DefaultImpls {
        @Deprecated
        @Deprecated
        public static void onIntentResult(IIntentResultCallBack iIntentResultCallBack, String str, int i, boolean z) {
            IIntentResultCallBack.super.onIntentResult(str, i, z);
        }

        @Deprecated
        public static void onIntentResultCodeCallBack(IIntentResultCallBack iIntentResultCallBack, String str, int i, int i2) {
            IIntentResultCallBack.super.onIntentResultCodeCallBack(str, i, i2);
        }
    }

    @Deprecated
    default void onIntentResult(String str, int i, boolean z) {
        LogUtil.w("IIntentResultCallBack", "onIntentResult is Deprecated,please use onIntentResultCodeCallBack first");
    }

    default void onIntentResultCodeCallBack(String str, int i, int i2) {
        LogUtil.d("IIntentResultCallBack", "onIntentResultCodeCallBack");
    }
}
