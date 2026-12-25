package com.oplus.systemui.statusbar.observer;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.function.Function;
import kotlin.jvm.internal.Ref$IntRef;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class MiniGameModeObserver extends AbstractObserver {
    public static final Companion Companion = new Companion();
    private static final String IN_MINI_GAME_MODE = "mini_gamemode_value";
    private static final String TAG = "MiniGameModeObserver";
    public boolean isInMiniGameMode;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.observer.MiniGameModeObserver$inMiniGameMode$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements LogUtil.IDebug {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // com.oplusos.systemui.common.util.LogUtil.IDebug
        public final String debugInfo() {
            return "fail to get mini game mode setting";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.observer.MiniGameModeObserver$inMiniGameMode$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements LogUtil.IDebug {
        public /* synthetic */ Ref$IntRef $value;

        @Override // com.oplusos.systemui.common.util.LogUtil.IDebug
        public final String debugInfo() {
            return ListPopupWindow$$ExternalSyntheticOutline0.m(this.$value.element, "Notification--miniGameMode ");
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return "mini_gamemode_value";
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toGlobalUri();
    }

    public final boolean inMiniGameMode() throws NumberFormatException {
        int i;
        Context context = getContext();
        if (context == null) {
            return false;
        }
        String globalStringValue = MultiUserContentHelper.Companion.getGlobalStringValue(context, "mini_gamemode_value");
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        if (!TextUtils.isEmpty(globalStringValue)) {
            if (globalStringValue != null) {
                try {
                    i = Integer.parseInt(globalStringValue);
                } catch (NumberFormatException unused) {
                    LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, null, AnonymousClass1.INSTANCE, 4);
                }
            } else {
                i = 0;
            }
            ref$IntRef.element = i;
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$value = ref$IntRef;
        VarHandle.storeStoreFence();
        LogUtil.i$default(LogUtil.TAG_NOTIFICATION, TAG, null, anonymousClass2, 4);
        return (ref$IntRef.element & 1) != 0;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onChange(boolean z) {
        this.isInMiniGameMode = inMiniGameMode();
        super.onChange(z);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        super.onRegister(context);
        this.isInMiniGameMode = inMiniGameMode();
    }
}
