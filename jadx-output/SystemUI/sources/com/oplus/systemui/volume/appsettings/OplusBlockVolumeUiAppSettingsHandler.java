package com.oplus.systemui.volume.appsettings;

import android.content.Context;
import android.os.Handler;
import androidx.media3.session.MediaControllerImplLegacy$$ExternalSyntheticOutline0;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.CommonProcessObserverEx;
import com.oplus.systemui.common.appsettings.OplusAppSettingsParser;
import com.oplus.systemui.common.appsettings.OplusGameModeAppSettingsHandler;
import com.oplus.systemui.statusbar.CommonProcessObserver;
import com.oplus.systemui.volume.manager.VolumeManager;
import com.oplus.systemui.volume.manager.VolumeSupplyExportApi;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusBlockVolumeUiAppSettingsHandler extends OplusGameModeAppSettingsHandler implements CommonProcessObserverEx.ICommonProcessObserver {
    public static final Companion Companion = new Companion();
    public static final String KEY_SYS_VOLUME_UI_STATE = "oplus_sys_volume_ui_state";
    private static final String TAG = "OplusBlockVolumeUiAppSettingsHandler";
    public volatile int assistantPid;
    private final Executor bgExecutor;
    private final CommonProcessObserver commonProcessObserver;
    public volatile boolean effectiveBlock;
    public volatile boolean hasRegisteredProcessObserver;
    private final OplusBlockVolumeUiAppSettingsHandler$volumeInterceptCallback$1 volumeInterceptCallback;
    private final VolumeManager volumeManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.appsettings.OplusBlockVolumeUiAppSettingsHandler$onProcessDied$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ String $diedPkg;
        public /* synthetic */ int $pid;
        public /* synthetic */ OplusBlockVolumeUiAppSettingsHandler this$0;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.volume.appsettings.OplusBlockVolumeUiAppSettingsHandler$onProcessDied$1$1, reason: invalid class name and collision with other inner class name */
        public final class C10061 implements LogUtil.IDebug {
            public /* synthetic */ String $diedPkg;
            public /* synthetic */ int $pid;

            @Override // com.oplusos.systemui.common.util.LogUtil.IDebug
            public final String debugInfo() {
                return MediaControllerImplLegacy$$ExternalSyntheticOutline0.m(this.$pid, "assistant process died pid=", " pkg=", this.$diedPkg, ", deep reset volume block");
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.this$0.assistantPid == -1 || this.this$0.assistantPid != this.$pid) {
                return;
            }
            String tag = this.this$0.getTag();
            String subTag = this.this$0.getSubTag();
            int i = this.$pid;
            String str = this.$diedPkg;
            C10061 c10061 = new C10061();
            c10061.$pid = i;
            c10061.$diedPkg = str;
            VarHandle.storeStoreFence();
            LogUtil.i$default(tag, subTag, null, c10061, 4);
            this.this$0.clearParsedCache();
            this.this$0.assistantPid = -1;
            OplusBlockVolumeUiAppSettingsHandler oplusBlockVolumeUiAppSettingsHandler = this.this$0;
            oplusBlockVolumeUiAppSettingsHandler.currentFlag = oplusBlockVolumeUiAppSettingsHandler.defaultFlag;
            oplusBlockVolumeUiAppSettingsHandler.onFlagReset();
            this.this$0.updateProcessObserverRegistration();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.volume.appsettings.OplusBlockVolumeUiAppSettingsHandler$updateEffectiveBlock$1, reason: invalid class name and case insensitive filesystem */
    public final class C22981 implements LogUtil.IDebug {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ boolean $shouldBlock;
        public /* synthetic */ OplusBlockVolumeUiAppSettingsHandler this$0;

        public /* synthetic */ C22981(int i) {
            this.$r8$classId = i;
        }

        @Override // com.oplusos.systemui.common.util.LogUtil.IDebug
        public final String debugInfo() {
            switch (this.$r8$classId) {
                case 0:
                    int currentFlag = this.this$0.getCurrentFlag();
                    boolean z = this.$shouldBlock;
                    boolean z2 = this.this$0.effectiveBlock;
                    StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("updateEffectiveBlock flag=", currentFlag, " shouldBlock=", " preBlock=", z);
                    sbM.append(z2);
                    return sbM.toString();
                default:
                    return PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("updateProcessObserverRegistration shouldObserve=", " hasRegisteredProcessObserver=", this.$shouldBlock, this.this$0.hasRegisteredProcessObserver);
            }
        }
    }

    public OplusBlockVolumeUiAppSettingsHandler(Context context, Handler handler, Executor executor, VolumeManager volumeManager, CommonProcessObserver commonProcessObserver) {
        super(context, KEY_SYS_VOLUME_UI_STATE, LogUtil.TAG_VOLUME, TAG, handler, executor, 0);
        this.bgExecutor = executor;
        this.volumeManager = volumeManager;
        this.commonProcessObserver = commonProcessObserver;
        this.assistantPid = -1;
        OplusBlockVolumeUiAppSettingsHandler$volumeInterceptCallback$1 oplusBlockVolumeUiAppSettingsHandler$volumeInterceptCallback$1 = new OplusBlockVolumeUiAppSettingsHandler$volumeInterceptCallback$1();
        oplusBlockVolumeUiAppSettingsHandler$volumeInterceptCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.volumeInterceptCallback = oplusBlockVolumeUiAppSettingsHandler$volumeInterceptCallback$1;
    }

    @Override // com.oplus.systemui.common.appsettings.OplusGameModeAppSettingsHandler, com.oplus.systemui.common.appsettings.OplusAbstractAppSettingsHandler
    public void onAppSettingsValueChanged(String str) {
        List<String> extraTokens;
        String str2;
        Integer intOrNull;
        super.onAppSettingsValueChanged(str);
        OplusAppSettingsParser.LinearParseResult cachedParsed = getCachedParsed();
        this.assistantPid = (cachedParsed == null || (extraTokens = cachedParsed.getExtraTokens()) == null || (str2 = (String) CollectionsKt___CollectionsKt.getOrNull(extraTokens, 0)) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) == null) ? -1 : intOrNull.intValue();
        updateProcessObserverRegistration();
    }

    @Override // com.oplus.systemui.common.appsettings.OplusGameModeAppSettingsHandler
    public void onFlagApplied(OplusAppSettingsParser.LinearParseResult linearParseResult) {
        updateEffectiveBlock();
    }

    @Override // com.oplus.systemui.common.appsettings.OplusGameModeAppSettingsHandler
    public final void onFlagReset() {
        updateEffectiveBlock();
    }

    @Override // com.android.systemui.statusbar.CommonProcessObserverEx.ICommonProcessObserver
    public void onProcessDied(int i, int i2, String str) {
        Executor executor = this.bgExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        anonymousClass1.$pid = i;
        anonymousClass1.$diedPkg = str;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    @Override // com.oplus.systemui.common.appsettings.OplusGameModeAppSettingsHandler, com.oplus.systemui.common.appsettings.OplusAbstractAppSettingsHandler
    public final void onStart() {
        super.onStart();
        this.volumeManager.addCallBack(VolumeManager.INTERCEPT_VOLUME_GAME_ASSISTANT_TAG, this.volumeInterceptCallback);
    }

    public final void updateEffectiveBlock() {
        int i = 0;
        boolean z = (getCurrentFlag() & 1) != 0;
        String tag = getTag();
        String subTag = getSubTag();
        C22981 c22981 = new C22981(i);
        c22981.this$0 = this;
        c22981.$shouldBlock = z;
        VarHandle.storeStoreFence();
        LogUtil.i$default(tag, subTag, null, c22981, 4);
        if (z == this.effectiveBlock) {
            return;
        }
        boolean z2 = this.effectiveBlock;
        this.effectiveBlock = z;
        if (!this.effectiveBlock || z2) {
            return;
        }
        VolumeSupplyExportApi.dismissVolumeDialog();
    }

    public final void updateProcessObserverRegistration() {
        int i = 1;
        boolean z = this.assistantPid != -1;
        String tag = getTag();
        String subTag = getSubTag();
        C22981 c22981 = new C22981(i);
        c22981.$shouldBlock = z;
        c22981.this$0 = this;
        VarHandle.storeStoreFence();
        LogUtil.i$default(tag, subTag, null, c22981, 4);
        if (z && !this.hasRegisteredProcessObserver) {
            this.commonProcessObserver.addProcessObserver(this);
            this.hasRegisteredProcessObserver = true;
        } else {
            if (z || !this.hasRegisteredProcessObserver) {
                return;
            }
            this.commonProcessObserver.removeProcessObserver(this);
            this.hasRegisteredProcessObserver = false;
        }
    }
}
