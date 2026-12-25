package com.oplus.systemui.keyguard.wallpaper.uiengine;

import android.app.WallpaperManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.UserManager;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.core.graphics.drawable.DrawableKt;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.settingslib.volume.MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.oplus.charge.viewmodel.OplusChargeAnimController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl;
import com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialUtils;
import com.oplus.systemui.keyguard.watcher.OplusKeyguardWatcher;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.File;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class EngineWallpaperHelper extends BaseWallpaperHelper implements OplusKeyguardWatcher.Observer {
    public static final Companion Companion = new Companion();
    private static final String TAG = "EngineWallpaperHelper";
    public boolean isUserSwtitching;
    private Drawable mDrawable;
    public boolean mEnable;
    public boolean mFirstEnable;
    private final OplusKeyguardWatcher mOplusKeyguardWatcher;
    private final KeyguardUpdateMonitorCallback userSwitchingCallback;
    private final EngineWallpaperInfo wallpaperInfo;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.uiengine.EngineWallpaperHelper$onSetBackground$3, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass3 implements Runnable {
        public /* synthetic */ Bitmap $bitmap;
        public /* synthetic */ int $curUser;
        public /* synthetic */ EngineWallpaperHelper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Object objM10817constructorimpl;
            EngineWallpaperHelper engineWallpaperHelper = this.this$0;
            Bitmap bitmap = this.$bitmap;
            int i = this.$curUser;
            try {
                Integer numValueOf = null;
                KgdLogUtil.i(EngineWallpaperHelper.TAG, "set lockscreen wallpaper: bitmap:" + bitmap + " isRecycled=" + (bitmap != null ? Boolean.valueOf(bitmap.isRecycled()) : null) + " curUser=" + i);
                if (bitmap != null) {
                    Bitmap bitmap2 = !bitmap.isRecycled() ? bitmap : null;
                    if (bitmap2 != null) {
                        Context context = ((BaseWallpaperHelper) engineWallpaperHelper).mContext;
                        Bitmap.Config config = bitmap2.getConfig();
                        if (config == null) {
                            config = Bitmap.Config.RGB_565;
                        }
                        numValueOf = Integer.valueOf(WallpaperManager.getInstance(((BaseWallpaperHelper) engineWallpaperHelper).mContext).setBitmap(PictorialUtils.createCenterCropBitmapIfNeedForPhone(context, bitmap, config), null, false, 2, i));
                    }
                }
                objM10817constructorimpl = Result.m10817constructorimpl(numValueOf);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("set lockscreen wallpaper error: $", thM10818exceptionOrNullimpl.getMessage(), EngineWallpaperHelper.TAG);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.uiengine.EngineWallpaperHelper$onSetBackground$4, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass4 implements Runnable {
        public /* synthetic */ int $curUser;
        public /* synthetic */ EngineWallpaperHelper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Object objM10817constructorimpl;
            EngineWallpaperHelper engineWallpaperHelper = this.this$0;
            try {
                WallpaperManager.getInstance(((BaseWallpaperHelper) engineWallpaperHelper).mContext).clearWallpaper(2, this.$curUser);
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("clear lockscreen wallpaper error: $", thM10818exceptionOrNullimpl.getMessage(), EngineWallpaperHelper.TAG);
            }
        }
    }

    public EngineWallpaperHelper(Context context) {
        super(context);
        OplusKeyguardWatcher companion = OplusKeyguardWatcher.Companion.getInstance();
        this.mOplusKeyguardWatcher = companion;
        this.mFirstEnable = true;
        EngineWallpaperHelper$userSwitchingCallback$1 engineWallpaperHelper$userSwitchingCallback$1 = new EngineWallpaperHelper$userSwitchingCallback$1();
        engineWallpaperHelper$userSwitchingCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.userSwitchingCallback = engineWallpaperHelper$userSwitchingCallback$1;
        companion.addCallback((OplusKeyguardWatcher.Observer) this);
        KeyguardUpdateMonitor keyguardUpdateMonitor = (KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class);
        if (keyguardUpdateMonitor != null) {
            keyguardUpdateMonitor.registerCallback(engineWallpaperHelper$userSwitchingCallback$1);
        }
        this.mFirstEnable = true;
        this.wallpaperInfo = new EngineWallpaperInfo();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public Bitmap copyWallpaperBitmapSafely() {
        Bitmap bitmapOrNull;
        Drawable wallpaper = getWallpaper();
        if (wallpaper != null && (bitmapOrNull = DrawableKt.toBitmapOrNull(wallpaper, wallpaper.getIntrinsicWidth(), wallpaper.getIntrinsicHeight(), null)) != null) {
            if (bitmapOrNull.isRecycled()) {
                bitmapOrNull = null;
            }
            if (bitmapOrNull != null) {
                Bitmap.Config config = bitmapOrNull.getConfig();
                config.getClass();
                return bitmapOrNull.copy(config, bitmapOrNull.isMutable());
            }
        }
        return null;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public void disable(BaseWallpaperHelper baseWallpaperHelper) {
        super.disable(baseWallpaperHelper);
        KgdLogUtil.i(TAG, "disable");
        this.mDrawable = null;
        this.mEnable = false;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public void enable(BaseWallpaperHelper baseWallpaperHelper) {
        super.enable(baseWallpaperHelper);
        KgdLogUtil.i(TAG, "enable");
        this.mEnable = true;
    }

    public final OplusKeyguardWatcher getMOplusKeyguardWatcher() {
        return this.mOplusKeyguardWatcher;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public Drawable getWallpaper() {
        return this.mDrawable;
    }

    @Override // com.oplus.systemui.keyguard.watcher.OplusKeyguardWatcher.Observer
    public void onSetBackground(Drawable drawable) {
        super.onSetBackground(drawable);
        OplusKeyguardViewMediatorExImpl oplusKeyguardViewMediatorExImpl = (OplusKeyguardViewMediatorExImpl) ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusKeyguardViewMediatorEx();
        String keyguardLockResPath = KeyguardUtils.Companion.getKeyguardLockResPath(this.mContext);
        if (keyguardLockResPath == null || !new File(keyguardLockResPath).exists()) {
            return;
        }
        if (drawable == null) {
            this.mDrawable = null;
            KgdLogUtil.i(TAG, "onSetBackground drawable = null");
        } else if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            if (bitmap == null || bitmap.isRecycled()) {
                this.mDrawable = null;
                KgdLogUtil.i(TAG, "onSetBackground drawable = null or isRecycled");
            } else {
                this.mDrawable = new BitmapDrawable(this.mContext.getResources(), bitmap);
            }
        } else {
            this.mDrawable = drawable;
        }
        if (drawable != null) {
            OplusChargeAnimController$$ExternalSyntheticOutline0.m(TAG, FloatList$$ExternalSyntheticOutline0.m("drawable: ", drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), ", ", ", mFirstEnable:"), this.mFirstEnable);
            if (this.mFirstEnable) {
                this.mFirstEnable = false;
            }
        }
        onWallpaperChange(2);
        String str = TAG;
        KgdLogUtil.i(str, "try to set lock screen drawable: cur:" + this.mDrawable + " update:" + drawable);
        if (this.mEnable) {
            if (!UserManager.get(this.mContext).isUserUnlocked(0)) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str, "-->try to set lock screen drawable: is not user unlock", "SystemUi--Keyguard");
                    return;
                }
                return;
            }
            if (this.isUserSwtitching || oplusKeyguardViewMediatorExImpl.isMultiUserBeginSwitch()) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    MediaSessions$MediaControllerRecord$$ExternalSyntheticOutline0.m(str, "-->is userSwitch, no need set lockscreen wallpaper", "SystemUi--Keyguard");
                }
                this.isUserSwtitching = false;
                return;
            }
            int currentUser = KeyguardUpdateMonitor.getCurrentUser();
            if (drawable != null) {
                Bitmap bitmapOrNull = DrawableKt.toBitmapOrNull(drawable, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), null);
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.this$0 = this;
                anonymousClass3.$bitmap = bitmapOrNull;
                anonymousClass3.$curUser = currentUser;
                VarHandle.storeStoreFence();
                PictorialUtils.runOnWorkThread(anonymousClass3);
                return;
            }
            KgdLogUtil.i(str, "clear lockscreen wallpaper, curUser=" + currentUser);
            AnonymousClass4 anonymousClass4 = new AnonymousClass4();
            anonymousClass4.this$0 = this;
            anonymousClass4.$curUser = currentUser;
            VarHandle.storeStoreFence();
            PictorialUtils.runOnWorkThread(anonymousClass4);
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public final int type() {
        return 2;
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper
    public EngineWallpaperInfo getWallpaperInfo() {
        return this.wallpaperInfo;
    }
}
