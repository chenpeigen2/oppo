package com.android.systemui.statusbar.phone;

import android.animation.TimeInterpolator;
import android.graphics.Color;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.systemui.dock.DockManager;
import com.android.systemui.scrim.ScrimView;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class ScrimState {
    public static final /* synthetic */ ScrimState[] $VALUES;
    public static final ScrimState AOD;
    public static final ScrimState BOUNCER;
    public static final ScrimState BOUNCER_SCRIMMED;
    public static final ScrimState BRIGHTNESS_MIRROR;
    public static final ScrimState DREAMING;
    public static final ScrimState GLANCEABLE_HUB;
    public static final ScrimState GLANCEABLE_HUB_OVER_DREAM;
    public static final ScrimState KEYGUARD;
    public static final ScrimState OFF;
    public static final ScrimState PULSING;
    public static final ScrimState SHADE_LOCKED;
    public static final ScrimState UNINITIALIZED;
    public static final ScrimState UNLOCKED;
    float mAodFrontScrimAlpha;
    int mBackgroundColor;
    float mBehindAlpha;
    boolean mClipQsScrim;
    ScrimControllerEx mControllerEx;
    float mDefaultScrimAlpha;
    boolean mDisplayRequiresBlanking;
    DockManager mDockManager;
    DozeParameters mDozeParameters;
    ScrimStateEx mExt;
    public float mFrontAlpha;
    boolean mKeyguardFadingAway;
    long mKeyguardFadingAwayDuration;
    public boolean mLaunchingAffordanceWithPreview;
    float mNotifAlpha;
    boolean mOccludeAnimationPlaying;
    ScrimView mScrimBehind;
    float mScrimBehindAlphaKeyguard;
    ScrimView mScrimInFront;
    boolean mWakeLockScreenSensorActive;
    boolean mBlankScreen = false;
    long mAnimationDuration = 220;
    int mFrontTint = 0;
    int mBehindTint = 0;
    int mNotifTint = 0;
    int mBouncerSurfaceColor = 0;
    int mShadePanelColor = 0;
    int mNotificationScrimColor = 0;
    boolean mAnimateChange = true;
    TimeInterpolator mInterpolator = null;
    protected float mNotifBlurRadius = 0.0f;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ScrimState$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    enum AnonymousClass1 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            int i = this.mBackgroundColor;
            this.mFrontTint = i;
            this.mBehindTint = i;
            this.mFrontAlpha = 1.0f;
            this.mBehindAlpha = 1.0f;
            if (scrimState == ScrimState.AOD) {
                this.mAnimateChange = false;
            } else {
                this.mAnimationDuration = 1000L;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ScrimState$10, reason: invalid class name */
    /* loaded from: classes4.dex */
    enum AnonymousClass10 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            int i = this.mShadePanelColor;
            this.mBehindTint = i;
            this.mBehindAlpha = ScrimState.m6779$$Nest$smgetColorAlpha(i);
            int i2 = this.mNotificationScrimColor;
            this.mNotifTint = i2;
            this.mNotifAlpha = ScrimState.m6779$$Nest$smgetColorAlpha(i2);
            this.mFrontAlpha = 0.0f;
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public void setNotificationScrimColor(int i) {
            super.setNotificationScrimColor(i);
            int i2 = this.mNotificationScrimColor;
            this.mNotifTint = i2;
            this.mNotifAlpha = ScrimState.m6779$$Nest$smgetColorAlpha(i2);
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public void setShadePanelColor(int i) {
            super.setShadePanelColor(i);
            int i2 = this.mShadePanelColor;
            this.mBehindTint = i2;
            this.mBehindAlpha = ScrimState.m6779$$Nest$smgetColorAlpha(i2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ScrimState$11, reason: invalid class name */
    /* loaded from: classes4.dex */
    enum AnonymousClass11 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            this.mBehindTint = this.mBackgroundColor;
            this.mNotifTint = this.mNotificationScrimColor;
            this.mBehindAlpha = 0.0f;
            this.mNotifAlpha = 0.0f;
            this.mFrontAlpha = 0.0f;
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public void setNotificationScrimColor(int i) {
            super.setNotificationScrimColor(i);
            this.mNotifTint = this.mNotificationScrimColor;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ScrimState$12, reason: invalid class name */
    /* loaded from: classes4.dex */
    enum AnonymousClass12 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            int i = this.mShadePanelColor;
            this.mBehindTint = i;
            this.mBehindAlpha = ScrimState.m6779$$Nest$smgetColorAlpha(i);
            int i2 = this.mNotificationScrimColor;
            this.mNotifTint = i2;
            this.mNotifAlpha = ScrimState.m6779$$Nest$smgetColorAlpha(i2);
            this.mFrontAlpha = 0.0f;
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public void setNotificationScrimColor(int i) {
            super.setNotificationScrimColor(i);
            int i2 = this.mNotificationScrimColor;
            this.mNotifTint = i2;
            this.mNotifAlpha = ScrimState.m6779$$Nest$smgetColorAlpha(i2);
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public void setShadePanelColor(int i) {
            super.setShadePanelColor(i);
            int i2 = this.mShadePanelColor;
            this.mBehindTint = i2;
            this.mBehindAlpha = ScrimState.m6779$$Nest$smgetColorAlpha(i2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ScrimState$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass2 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            this.mBlankScreen = false;
            if (scrimState == ScrimState.AOD) {
                this.mFrontTint = 0;
                this.mBehindTint = 0;
                this.mNotifTint = this.mControllerEx.getNotificationScrimBgColor(this.mScrimBehind.getContext());
                this.mFrontAlpha = 0.0f;
                this.mBehindAlpha = 0.0f;
                this.mNotifAlpha = 0.0f;
                this.mAnimationDuration = 0L;
                this.mAnimateChange = false;
                return;
            }
            this.mFrontTint = 0;
            this.mBehindTint = 0;
            this.mNotifTint = this.mControllerEx.getNotificationScrimBgColor(this.mScrimBehind.getContext());
            this.mFrontAlpha = 0.0f;
            this.mBehindAlpha = 0.0f;
            this.mNotifAlpha = 0.0f;
            this.mAnimationDuration = 0L;
            this.mAnimateChange = false;
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public void setNotificationScrimColor(int i) {
            super.setNotificationScrimColor(i);
            this.mNotifTint = this.mNotificationScrimColor;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ScrimState$3, reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass3 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            this.mBehindAlpha = 0.0f;
            this.mBehindTint = this.mExt.adjustBouncerBehindTint(this.mBehindTint);
            this.mNotifAlpha = this.mExt.adjustBouncerNotifAlpha(this.mNotifAlpha);
            this.mFrontAlpha = 0.0f;
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public void setBouncerSurfaceColor(int i) {
            super.setBouncerSurfaceColor(i);
            int i2 = this.mBouncerSurfaceColor;
            this.mNotifTint = i2;
            this.mBehindTint = i2;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ScrimState$4, reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass4 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            if (scrimState == ScrimState.SHADE_LOCKED || scrimState == ScrimState.UNLOCKED) {
                this.mBehindAlpha = scrimState.getBehindAlpha();
                this.mNotifAlpha = scrimState.getNotifAlpha();
            } else {
                this.mNotifAlpha = 0.0f;
                this.mBehindAlpha = 0.0f;
            }
            float fM6779$$Nest$smgetColorAlpha = ScrimState.m6779$$Nest$smgetColorAlpha(this.mBouncerSurfaceColor);
            this.mFrontAlpha = fM6779$$Nest$smgetColorAlpha;
            this.mFrontTint = this.mBouncerSurfaceColor;
            this.mFrontAlpha = this.mExt.adjustBouncerScrimmedFrontAlpha(fM6779$$Nest$smgetColorAlpha);
            this.mFrontTint = this.mExt.adjustBouncerScrimmedFrontTint(this.mFrontTint);
            this.mAnimateChange = true;
            this.mAnimationDuration = 180L;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ScrimState$5, reason: invalid class name */
    /* loaded from: classes4.dex */
    enum AnonymousClass5 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            if (!this.mExt.isOplusLogic()) {
                int i = this.mShadePanelColor;
                this.mBehindTint = i;
                this.mBehindAlpha = ScrimState.m6779$$Nest$smgetColorAlpha(i);
                int i2 = this.mNotificationScrimColor;
                this.mNotifTint = i2;
                this.mNotifAlpha = ScrimState.m6779$$Nest$smgetColorAlpha(i2);
                this.mFrontAlpha = 0.0f;
                return;
            }
            if (!this.mExt.isOplusLogic()) {
                this.mBehindAlpha = 1.0f;
                this.mNotifAlpha = 1.0f;
                this.mFrontAlpha = 0.0f;
                this.mBehindTint = this.mBackgroundColor;
                return;
            }
            this.mBehindAlpha = this.mClipQsScrim ? 1.0f : this.mDefaultScrimAlpha;
            this.mNotifAlpha = 1.0f;
            this.mFrontAlpha = 0.0f;
            if (!this.mExt.isOplusLogic()) {
                this.mBehindTint = -16777216;
                return;
            }
            this.mBehindTint = this.mControllerEx.getNotificationScrimBgColor(this.mScrimBehind.getContext());
            this.mNotifTint = this.mControllerEx.getNotificationScrimBgColor(this.mScrimBehind.getContext());
            if (!this.mClipQsScrim || scrimState == ScrimState.BRIGHTNESS_MIRROR) {
                return;
            }
            updateScrimColor(this.mScrimBehind, this.mBackgroundColor);
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public void setDefaultScrimAlpha(float f) {
            super.setDefaultScrimAlpha(f);
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public void setNotificationScrimColor(int i) {
            super.setNotificationScrimColor(i);
            int i2 = this.mNotificationScrimColor;
            this.mNotifTint = i2;
            this.mNotifAlpha = ScrimState.m6779$$Nest$smgetColorAlpha(i2);
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public void setShadePanelColor(int i) {
            super.setShadePanelColor(i);
            int i2 = this.mShadePanelColor;
            this.mBehindTint = i2;
            this.mBehindAlpha = ScrimState.m6779$$Nest$smgetColorAlpha(i2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ScrimState$6, reason: invalid class name */
    /* loaded from: classes4.dex */
    enum AnonymousClass6 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            this.mBehindAlpha = 0.0f;
            this.mFrontAlpha = 0.0f;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ScrimState$7, reason: invalid class name */
    /* loaded from: classes4.dex */
    enum AnonymousClass7 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public float getMaxLightRevealScrimAlpha() {
            return 0.0f;
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final boolean isLowPowerState() {
            return false;
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            if (scrimState != ScrimState.AOD && this.mExt.shouldShowKGClockWhileEnterAod()) {
                this.mFrontTint = 0;
                this.mNotifTint = 0;
                this.mFrontAlpha = 0.0f;
                this.mNotifAlpha = 0.0f;
                this.mBehindTint = 0;
                this.mBehindAlpha = 0.0f;
                this.mAnimationDuration = 0L;
                this.mAnimateChange = false;
            }
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final boolean shouldBlendWithMainColor() {
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ScrimState$8, reason: invalid class name */
    /* loaded from: classes4.dex */
    enum AnonymousClass8 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            this.mFrontAlpha = this.mAodFrontScrimAlpha;
            if (Boolean.TRUE.equals(Boolean.valueOf(this.mExt.shouldShowKGClockWhileEnterAod()))) {
                this.mBehindTint = 0;
                this.mFrontTint = 0;
            } else {
                this.mBehindTint = -16777216;
                this.mFrontTint = -16777216;
            }
            this.mBlankScreen = this.mDisplayRequiresBlanking;
            this.mAnimationDuration = this.mWakeLockScreenSensorActive ? 1000L : 220L;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.ScrimState$9, reason: invalid class name */
    /* loaded from: classes2.dex */
    enum AnonymousClass9 extends ScrimState {
        @Override // com.android.systemui.statusbar.phone.ScrimState
        public final void prepare(ScrimState scrimState) {
            this.mBehindAlpha = 0.0f;
            this.mNotifAlpha = 0.0f;
            this.mFrontAlpha = 0.0f;
            this.mAnimationDuration = this.mKeyguardFadingAway ? this.mKeyguardFadingAwayDuration : OplusCentralSurfacesEx.Companion.fadeKeyguardDuration(this.mScrimBehind.getContext());
            ScrimState scrimState2 = ScrimState.AOD;
            if (scrimState != scrimState2) {
                ScrimState scrimState3 = ScrimState.PULSING;
            }
            this.mAnimateChange = false;
            this.mFrontTint = 0;
            this.mBehindTint = this.mBackgroundColor;
            this.mBlankScreen = false;
            if (this.mExt.isOplusLogic()) {
                this.mBehindTint = this.mBackgroundColor;
                this.mNotifTint = this.mControllerEx.getNotificationScrimBgColor(this.mScrimBehind.getContext());
            }
            if (!this.mDisplayRequiresBlanking || scrimState != scrimState2) {
                int i = this.mShadePanelColor;
                this.mBehindTint = i;
                this.mBehindAlpha = ScrimState.m6779$$Nest$smgetColorAlpha(i);
                int i2 = this.mNotificationScrimColor;
                this.mNotifTint = i2;
                this.mNotifAlpha = ScrimState.m6779$$Nest$smgetColorAlpha(i2);
                this.mFrontAlpha = 0.0f;
                return;
            }
            updateScrimColor(this.mScrimInFront, this.mBackgroundColor);
            updateScrimColor(this.mScrimBehind, this.mBackgroundColor);
            int i3 = this.mBackgroundColor;
            this.mFrontTint = i3;
            this.mBehindTint = i3;
            this.mBlankScreen = true;
            boolean zIsOplusLogic = this.mExt.isOplusLogic();
            boolean z = this.mClipQsScrim;
            if (!zIsOplusLogic) {
                if (z) {
                    updateScrimColor(this.mScrimBehind, this.mBackgroundColor);
                }
            } else {
                if (!z || scrimState == ScrimState.BRIGHTNESS_MIRROR) {
                    return;
                }
                updateScrimColor(this.mScrimBehind, this.mBackgroundColor);
            }
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public void setNotificationScrimColor(int i) {
            super.setNotificationScrimColor(i);
            int i2 = this.mNotificationScrimColor;
            this.mNotifTint = i2;
            this.mNotifAlpha = ScrimState.m6779$$Nest$smgetColorAlpha(i2);
        }

        @Override // com.android.systemui.statusbar.phone.ScrimState
        public void setShadePanelColor(int i) {
            super.setShadePanelColor(i);
            int i2 = this.mShadePanelColor;
            this.mBehindTint = i2;
            this.mBehindAlpha = ScrimState.m6779$$Nest$smgetColorAlpha(i2);
        }
    }

    /* renamed from: -$$Nest$smgetColorAlpha, reason: not valid java name */
    public static float m6779$$Nest$smgetColorAlpha(int i) {
        return Color.alpha(i) / 255.0f;
    }

    static {
        ScrimState scrimState = new ScrimState("UNINITIALIZED", 0);
        UNINITIALIZED = scrimState;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1("OFF", 1);
        OFF = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2("KEYGUARD", 2);
        KEYGUARD = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3("BOUNCER", 3);
        BOUNCER = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4("BOUNCER_SCRIMMED", 4);
        BOUNCER_SCRIMMED = anonymousClass4;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5("SHADE_LOCKED", 5);
        SHADE_LOCKED = anonymousClass5;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6("BRIGHTNESS_MIRROR", 6);
        BRIGHTNESS_MIRROR = anonymousClass6;
        AnonymousClass7 anonymousClass7 = new AnonymousClass7("AOD", 7);
        AOD = anonymousClass7;
        AnonymousClass8 anonymousClass8 = new AnonymousClass8("PULSING", 8);
        PULSING = anonymousClass8;
        AnonymousClass9 anonymousClass9 = new AnonymousClass9("UNLOCKED", 9);
        UNLOCKED = anonymousClass9;
        AnonymousClass10 anonymousClass10 = new AnonymousClass10("DREAMING", 10);
        DREAMING = anonymousClass10;
        AnonymousClass11 anonymousClass11 = new AnonymousClass11("GLANCEABLE_HUB", 11);
        GLANCEABLE_HUB = anonymousClass11;
        AnonymousClass12 anonymousClass12 = new AnonymousClass12("GLANCEABLE_HUB_OVER_DREAM", 12);
        GLANCEABLE_HUB_OVER_DREAM = anonymousClass12;
        $VALUES = new ScrimState[]{scrimState, anonymousClass1, anonymousClass2, anonymousClass3, anonymousClass4, anonymousClass5, anonymousClass6, anonymousClass7, anonymousClass8, anonymousClass9, anonymousClass10, anonymousClass11, anonymousClass12};
    }

    public ScrimState(String str, int i) {
    }

    public static ScrimState valueOf(String str) {
        return (ScrimState) Enum.valueOf(ScrimState.class, str);
    }

    public static ScrimState[] values() {
        return (ScrimState[]) $VALUES.clone();
    }

    public boolean getAnimateChange() {
        return this.mAnimateChange;
    }

    public long getAnimationDuration() {
        return this.mAnimationDuration;
    }

    public float getBehindAlpha() {
        return this.mBehindAlpha;
    }

    public int getBehindTint() {
        if (this.mExt.isOplusLogic() && (this == KEYGUARD || this == UNLOCKED)) {
            ScrimControllerEx scrimControllerEx = this.mControllerEx;
            if (scrimControllerEx.isQsVisible || scrimControllerEx.isKgNotificationCenter()) {
                this.mBehindTint = this.mControllerEx.getNotificationScrimBgColor(this.mScrimBehind.getContext());
            } else {
                this.mBehindTint = 0;
            }
        }
        return this.mBehindTint;
    }

    public boolean getBlanksScreen() {
        return this.mBlankScreen;
    }

    public ScrimStateEx getExt() {
        return this.mExt;
    }

    public float getFrontAlpha() {
        return this.mFrontAlpha;
    }

    public int getFrontTint() {
        return this.mFrontTint;
    }

    public float getMaxLightRevealScrimAlpha() {
        return 1.0f;
    }

    public float getNotifAlpha() {
        return this.mNotifAlpha;
    }

    public float getNotifBlurRadius() {
        return this.mNotifBlurRadius;
    }

    public int getNotifTint() {
        return this.mNotifTint;
    }

    public boolean isLowPowerState() {
        return this instanceof AnonymousClass1;
    }

    public void prepare(ScrimState scrimState) {
    }

    public void setAodFrontScrimAlpha(float f) {
        this.mAodFrontScrimAlpha = f;
    }

    public void setBouncerSurfaceColor(int i) {
        this.mBouncerSurfaceColor = i;
    }

    public void setClipQsScrim(boolean z) {
        this.mClipQsScrim = z;
    }

    public void setDefaultScrimAlpha(float f) {
        this.mDefaultScrimAlpha = f;
    }

    public void setNotifBlurRadius(float f) {
        this.mNotifBlurRadius = f;
    }

    public void setNotificationScrimColor(int i) {
        this.mNotificationScrimColor = i;
    }

    public void setOccludeAnimationPlaying(boolean z) {
        this.mOccludeAnimationPlaying = z;
    }

    public void setScrimBehindAlphaKeyguard(float f) {
        this.mScrimBehindAlphaKeyguard = f;
    }

    public void setShadePanelColor(int i) {
        this.mShadePanelColor = i;
    }

    public void setWakeLockScreenSensorActive(boolean z) {
        this.mWakeLockScreenSensorActive = z;
    }

    public boolean shouldBlendWithMainColor() {
        return !(this instanceof AnonymousClass4);
    }

    public final void updateScrimColor(ScrimView scrimView, int i) {
        TrackTracer.instantForGroup("scrim", scrimView == this.mScrimInFront ? "front_scrim_alpha" : "back_scrim_alpha", 255);
        TrackTracer.instantForGroup("scrim", scrimView == this.mScrimInFront ? "front_scrim_tint" : "back_scrim_tint", Color.alpha(i));
        scrimView.setTint(i);
        scrimView.setViewAlpha(1.0f);
    }
}
