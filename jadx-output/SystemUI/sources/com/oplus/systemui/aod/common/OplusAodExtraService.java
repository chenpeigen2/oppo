package com.oplus.systemui.aod.common;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.android.compose.nestedscroll.PriorityNestedScrollConnection$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardViewMediator;
import com.android.systemui.qs.deprecated.PagedTileLayout$2$$ExternalSyntheticOutline0;
import com.oplus.keyguard.OplusKeyguardDependencyExImpl;
import com.oplus.systemui.aod.OplusBitmojiAod;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.helper.AodStateHelper;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.aod.plugin.AodDataMigration;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.settingsvalue.AbsSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.io.PrintWriter;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusAodExtraService implements CoreStartable {
    private AodStateHelper aodStateHelper;
    private final Context context;
    private final Lazy dependencyExImpl;
    private final Lazy keyguardViewMediator;
    private OplusBitmojiAod mBitmojiAod;
    private Context mContext;

    public OplusAodExtraService(Context context, Lazy lazy, Lazy lazy2) {
        this.context = context;
        this.dependencyExImpl = lazy;
        this.keyguardViewMediator = lazy2;
        AodFeatureOption.INSTANCE.getClass();
        if (AodFeatureOption.isSupportAod()) {
            OplusBitmojiAod companion = OplusBitmojiAod.Companion.getInstance(context);
            this.mBitmojiAod = companion;
            if (companion != null) {
                companion.init();
            }
            this.mContext = context.getApplicationContext();
        }
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        OplusBitmojiAod oplusBitmojiAod;
        AodFeatureOption.INSTANCE.getClass();
        if (!AodFeatureOption.isSupportAod() || strArr.length < 2 || (oplusBitmojiAod = this.mBitmojiAod) == null) {
            return;
        }
        oplusBitmojiAod.dump(printWriter, (String[]) ArraysKt___ArraysJvmKt.copyOfRange(strArr, 2, strArr.length));
    }

    @Override // com.android.systemui.CoreStartable
    public final void onBootCompleted() {
        OplusBitmojiAod oplusBitmojiAod;
        AodFeatureOption.INSTANCE.getClass();
        if (!AodFeatureOption.isSupportAod() || (oplusBitmojiAod = this.mBitmojiAod) == null) {
            return;
        }
        oplusBitmojiAod.onBootCompleted();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    public final void onConfigurationChanged(Configuration configuration) throws Resources.NotFoundException {
        AodStateHelper aodStateHelper;
        int i;
        AodFeatureOption.INSTANCE.getClass();
        if (!AodFeatureOption.isSupportAod() || (aodStateHelper = this.aodStateHelper) == null || (i = configuration.uiMode & 48) == aodStateHelper.mUiMode) {
            return;
        }
        aodStateHelper.mUiMode = i;
        boolean z = AbsSettingsValueProxy.getSecureIntValue(aodStateHelper.mContext, "Setting_AodIsCreateGlobalThemeFile", 0) != 0;
        boolean z2 = AbsSettingsValueProxy.getSecureIntValue(aodStateHelper.mContext, "Setting_AodIsUserSwitching", 0, 0) != 0;
        LogUtil.i(LogUtil.TAG_AOD, "AodStateHelper", PriorityNestedScrollConnection$$ExternalSyntheticOutline0.m("onUiModeChanged isCreateGlobalThemeFile:", ", mUserSwitching:", z, z2));
        if (z2 || z) {
            return;
        }
        int integer = aodStateHelper.mContext.getResources().getInteger(R.integer.aod_clock_theme_type);
        PagedTileLayout$2$$ExternalSyntheticOutline0.m(integer, "onUiModeChanged clockType:", LogUtil.TAG_AOD, "AodStateHelper");
        ?? r1 = integer != 0 ? 1 : 0;
        AbsSettingsValueProxy.setSecureIntValue(aodStateHelper.mContext, "Setting_AodIsGlobalThemeClock", r1);
        AodData.getInstance(aodStateHelper.mContext).setIsGlobalThemeClock(r1);
        AodDataMigration.getInstance().setThemePreview(aodStateHelper.mContext);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() throws Resources.NotFoundException, NumberFormatException {
        AodFeatureOption.INSTANCE.getClass();
        if (AodFeatureOption.isSupportAod()) {
            OplusBitmojiAod oplusBitmojiAod = this.mBitmojiAod;
            if (oplusBitmojiAod != null) {
                oplusBitmojiAod.start();
            }
            if (this.aodStateHelper == null) {
                this.aodStateHelper = new AodStateHelper(this.mContext);
            }
        }
        ((OplusKeyguardDependencyExImpl) this.dependencyExImpl.get()).getOplusBlackScreenGestureControll().init(this.context);
        SmoothTransitionController.Companion.getInstance(this.context).init((KeyguardViewMediator) this.keyguardViewMediator.get());
    }
}
