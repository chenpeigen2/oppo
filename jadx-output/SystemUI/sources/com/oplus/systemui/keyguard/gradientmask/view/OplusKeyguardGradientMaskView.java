package com.oplus.systemui.keyguard.gradientmask.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplus.materialsdk.uxcolor.UxWallpaperColors;
import com.oplus.materialsdk.uxcolor.color.Material3ColorManager;
import com.oplus.materialsdk.uxcolor.color.MaterialStyle;
import com.oplus.systemui.R$styleable;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.utils.AodStyleTypeSettingsObserver;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.ScrimUtil;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKeyguardGradientMaskView extends FrameLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusKeyguardGradientMaskView";
    private GradientBlurImageView blurMaskView;
    private GradientColorImageView colorMaskView;
    public boolean isBottomAreaLight;
    public boolean isContentInflated;
    public boolean isLiveWallpaper;
    private Integer maskContentResId;
    public final int maskType;
    private Integer pendingSeedColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.gradientmask.view.OplusKeyguardGradientMaskView$onWallpaperChanged$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OplusKeyguardGradientMaskView.this.onWallpaperChanged(null, false, this);
        }
    }

    public OplusKeyguardGradientMaskView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.maskType = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.KeyguardMaskView, i, 0);
        int i2 = typedArrayObtainStyledAttributes.getInt(0, -1);
        this.maskType = i2;
        Integer numValueOf = null;
        if (i2 == 1) {
            FeatureOption.INSTANCE.getClass();
            if (!FeatureOption.isTablet()) {
                numValueOf = Integer.valueOf(R.layout.layout_keyguard_capsule_mask);
            }
        } else if (i2 == 2) {
            numValueOf = Integer.valueOf(R.layout.layout_keyguard_immersed_mask);
        }
        this.maskContentResId = numValueOf;
        typedArrayObtainStyledAttributes.recycle();
    }

    public static void showBlurMask$default(OplusKeyguardGradientMaskView oplusKeyguardGradientMaskView, boolean z, long j, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        oplusKeyguardGradientMaskView.ensureContentInflated();
        GradientBlurImageView gradientBlurImageView = oplusKeyguardGradientMaskView.blurMaskView;
        if (gradientBlurImageView != null) {
            gradientBlurImageView.showBlurMask(j, 0.3f, z);
        }
    }

    public static void showColorMask$default(OplusKeyguardGradientMaskView oplusKeyguardGradientMaskView, boolean z, long j, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        oplusKeyguardGradientMaskView.ensureContentInflated();
        GradientColorImageView gradientColorImageView = oplusKeyguardGradientMaskView.colorMaskView;
        if (gradientColorImageView != null) {
            gradientColorImageView.showColorMask(j, 0.3f, z);
        }
    }

    public final void applySeedColorState(int i) {
        if (this.isLiveWallpaper || this.isBottomAreaLight) {
            GradientColorImageView gradientColorImageView = this.colorMaskView;
            if (gradientColorImageView != null) {
                gradientColorImageView.setAvailableState(false);
                return;
            }
            return;
        }
        GradientColorImageView gradientColorImageView2 = this.colorMaskView;
        if (gradientColorImageView2 != null) {
            gradientColorImageView2.setAvailableState(true);
        }
        GradientColorImageView gradientColorImageView3 = this.colorMaskView;
        if (gradientColorImageView3 != null) {
            Context context = gradientColorImageView3.getContext();
            int i2 = UxWallpaperColors.COLOR_MIDDLE_GRAY;
            gradientColorImageView3.bottomMaskColor = new Material3ColorManager().getUxPn(context, i, false, 20.0d, MaterialStyle.CONTENT).intValue();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                KeyguardService$$ExternalSyntheticOutline0.m(gradientColorImageView3.bottomMaskColor, "applySeedColor, bottomMaskColor: ", "ColorMaskView-->", "SystemUi--Keyguard");
            }
            gradientColorImageView3.createMaskShader();
            gradientColorImageView3.invalidate();
        }
    }

    public final void ensureContentInflated() {
        Integer num;
        if (this.isContentInflated || (num = this.maskContentResId) == null) {
            return;
        }
        int iIntValue = num.intValue();
        if (ScrimUtil.isLowGaussianLevel(getContext(), false)) {
            return;
        }
        LayoutInflater.from(getContext()).inflate(iIntValue, (ViewGroup) this, true);
        this.colorMaskView = (GradientColorImageView) findViewById(R.id.color_mask_view);
        this.blurMaskView = (GradientBlurImageView) findViewById(R.id.blur_mask_view);
        this.isContentInflated = true;
        Integer num2 = this.pendingSeedColor;
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            this.pendingSeedColor = null;
            applySeedColorState(iIntValue2);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(this.maskType, "ensureContentInflated, maskType=", "OplusKeyguardGradientMaskView-->", "SystemUi--Keyguard");
        }
    }

    public final void onBottomAreaColorChanged(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("onBottomAreaColorChanged, isLight=", "OplusKeyguardGradientMaskView-->", "SystemUi--Keyguard", z);
        }
        this.isBottomAreaLight = z;
        if (this.isLiveWallpaper || z) {
            GradientColorImageView gradientColorImageView = this.colorMaskView;
            if (gradientColorImageView != null) {
                gradientColorImageView.setAvailableState(false);
                return;
            }
            return;
        }
        GradientColorImageView gradientColorImageView2 = this.colorMaskView;
        if (gradientColorImageView2 != null) {
            gradientColorImageView2.setAvailableState(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onWallpaperChanged(android.graphics.Bitmap r7, boolean r8, kotlin.coroutines.Continuation r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.oplus.systemui.keyguard.gradientmask.view.OplusKeyguardGradientMaskView.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.oplus.systemui.keyguard.gradientmask.view.OplusKeyguardGradientMaskView$onWallpaperChanged$1 r0 = (com.oplus.systemui.keyguard.gradientmask.view.OplusKeyguardGradientMaskView.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.keyguard.gradientmask.view.OplusKeyguardGradientMaskView$onWallpaperChanged$1 r0 = new com.oplus.systemui.keyguard.gradientmask.view.OplusKeyguardGradientMaskView$onWallpaperChanged$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            java.lang.Object r7 = r0.L$0
            android.graphics.Bitmap r7 = (android.graphics.Bitmap) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L72
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
            return r3
        L34:
            kotlin.ResultKt.throwOnFailure(r9)
            boolean r9 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r9 == 0) goto L4f
            java.lang.String r9 = "Keyguard"
            boolean r9 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r9)
            if (r9 == 0) goto L4f
            java.lang.String r9 = "onWallpaperChanged, isLiveWallpaper="
            java.lang.String r2 = "OplusKeyguardGradientMaskView-->"
            java.lang.String r5 = "SystemUi--Keyguard"
            com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0.m(r9, r2, r5, r8)
        L4f:
            r6.isLiveWallpaper = r8
            if (r8 != 0) goto L89
            boolean r9 = r6.isBottomAreaLight
            if (r9 == 0) goto L58
            goto L89
        L58:
            kotlinx.coroutines.CoroutineDispatcher r9 = kotlinx.coroutines.Dispatchers.getDefault()
            com.oplus.systemui.keyguard.gradientmask.view.OplusKeyguardGradientMaskView$onWallpaperChanged$seedColor$1 r2 = new com.oplus.systemui.keyguard.gradientmask.view.OplusKeyguardGradientMaskView$onWallpaperChanged$seedColor$1
            r2.<init>(r7, r3)
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            r0.Z$0 = r8
            r0.label = r4
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r9, r2, r0)
            if (r9 != r1) goto L72
            return r1
        L72:
            java.lang.Number r9 = (java.lang.Number) r9
            int r7 = r9.intValue()
            boolean r8 = r6.isContentInflated
            if (r8 == 0) goto L80
            r6.applySeedColorState(r7)
            goto L86
        L80:
            java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r7)
            r6.pendingSeedColor = r7
        L86:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L89:
            r6.pendingSeedColor = r3
            boolean r7 = r6.isContentInflated
            if (r7 == 0) goto L97
            com.oplus.systemui.keyguard.gradientmask.view.GradientColorImageView r6 = r6.colorMaskView
            if (r6 == 0) goto L97
            r7 = 0
            r6.setAvailableState(r7)
        L97:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.gradientmask.view.OplusKeyguardGradientMaskView.onWallpaperChanged(android.graphics.Bitmap, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void refreshMaskShowingStateInShowableClockSize(int i, int i2, int i3) {
        long j = 0;
        if (i == 1) {
            if (i2 == 2) {
                if (AodData.getInstance(getContext()).mAodOptionsMgr.isCurrentAodSwitchEnable() && AodStyleTypeSettingsObserver.Companion.getInstance().aodStyleType != 0) {
                    showColorMask$default(this, false, 0L, 6);
                    showBlurMask$default(this, false, 0L, 6);
                    return;
                }
                ensureContentInflated();
                GradientColorImageView gradientColorImageView = this.colorMaskView;
                if (gradientColorImageView != null) {
                    gradientColorImageView.showColorMask(250L, 0.2f, true);
                }
                ensureContentInflated();
                GradientBlurImageView gradientBlurImageView = this.blurMaskView;
                if (gradientBlurImageView != null) {
                    gradientBlurImageView.showBlurMask(250L, 0.2f, true);
                    return;
                }
                return;
            }
            if (i2 == 3) {
                GradientColorImageView gradientColorImageView2 = this.colorMaskView;
                if (gradientColorImageView2 != null) {
                    GradientColorImageView.hideColorMask$default(gradientColorImageView2, false, 0.0f, 6);
                }
                GradientBlurImageView gradientBlurImageView2 = this.blurMaskView;
                if (gradientBlurImageView2 != null) {
                    GradientBlurImageView.hideBlurMask$default(gradientBlurImageView2, false, 0.0f, 6);
                    return;
                }
                return;
            }
            if (i2 == 5) {
                showColorMask$default(this, false, 0L, 6);
                GradientBlurImageView gradientBlurImageView3 = this.blurMaskView;
                if (gradientBlurImageView3 != null) {
                    GradientBlurImageView.hideBlurMask$default(gradientBlurImageView3, false, 0.0f, 6);
                    return;
                }
                return;
            }
            GradientColorImageView gradientColorImageView3 = this.colorMaskView;
            if (gradientColorImageView3 != null) {
                GradientColorImageView.hideColorMask$default(gradientColorImageView3, false, 0.0f, 6);
            }
            GradientBlurImageView gradientBlurImageView4 = this.blurMaskView;
            if (gradientBlurImageView4 != null) {
                GradientBlurImageView.hideBlurMask$default(gradientBlurImageView4, false, 0.0f, 6);
                return;
            }
            return;
        }
        if (i == 2) {
            if (i2 == 2) {
                if (this.maskType == 1 && i3 == 2) {
                    j = 100;
                }
                showColorMask$default(this, true, j, 4);
                showBlurMask$default(this, true, j, 4);
                return;
            }
            if (i2 == 3) {
                GradientColorImageView gradientColorImageView4 = this.colorMaskView;
                if (gradientColorImageView4 != null) {
                    GradientColorImageView.hideColorMask$default(gradientColorImageView4, true, 0.0f, 6);
                }
                GradientBlurImageView gradientBlurImageView5 = this.blurMaskView;
                if (gradientBlurImageView5 != null) {
                    GradientBlurImageView.hideBlurMask$default(gradientBlurImageView5, true, 0.0f, 6);
                    return;
                }
                return;
            }
            if (i2 == 5) {
                showColorMask$default(this, true, 0L, 6);
                GradientBlurImageView gradientBlurImageView6 = this.blurMaskView;
                if (gradientBlurImageView6 != null) {
                    GradientBlurImageView.hideBlurMask$default(gradientBlurImageView6, true, 0.0f, 6);
                    return;
                }
                return;
            }
            GradientColorImageView gradientColorImageView5 = this.colorMaskView;
            if (gradientColorImageView5 != null) {
                GradientColorImageView.hideColorMask$default(gradientColorImageView5, true, 0.2f, 2);
            }
            GradientBlurImageView gradientBlurImageView7 = this.blurMaskView;
            if (gradientBlurImageView7 != null) {
                GradientBlurImageView.hideBlurMask$default(gradientBlurImageView7, true, 0.2f, 2);
                return;
            }
            return;
        }
        if (i == 3) {
            if (i2 == 2) {
                showColorMask$default(this, true, 0L, 6);
                showBlurMask$default(this, true, 0L, 6);
                return;
            }
            if (i2 == 3) {
                GradientColorImageView gradientColorImageView6 = this.colorMaskView;
                if (gradientColorImageView6 != null) {
                    GradientColorImageView.hideColorMask$default(gradientColorImageView6, false, 0.0f, 6);
                }
                GradientBlurImageView gradientBlurImageView8 = this.blurMaskView;
                if (gradientBlurImageView8 != null) {
                    GradientBlurImageView.hideBlurMask$default(gradientBlurImageView8, false, 0.0f, 6);
                    return;
                }
                return;
            }
            if (i2 == 5) {
                showColorMask$default(this, false, 0L, 6);
                GradientBlurImageView gradientBlurImageView9 = this.blurMaskView;
                if (gradientBlurImageView9 != null) {
                    GradientBlurImageView.hideBlurMask$default(gradientBlurImageView9, false, 0.0f, 6);
                    return;
                }
                return;
            }
            GradientColorImageView gradientColorImageView7 = this.colorMaskView;
            if (gradientColorImageView7 != null) {
                GradientColorImageView.hideColorMask$default(gradientColorImageView7, false, 0.0f, 6);
            }
            GradientBlurImageView gradientBlurImageView10 = this.blurMaskView;
            if (gradientBlurImageView10 != null) {
                GradientBlurImageView.hideBlurMask$default(gradientBlurImageView10, false, 0.0f, 6);
                return;
            }
            return;
        }
        if (i == 5) {
            if (i2 == 2) {
                showColorMask$default(this, true, 0L, 6);
                showBlurMask$default(this, true, 0L, 6);
                return;
            }
            if (i2 == 3) {
                GradientColorImageView gradientColorImageView8 = this.colorMaskView;
                if (gradientColorImageView8 != null) {
                    GradientColorImageView.hideColorMask$default(gradientColorImageView8, false, 0.0f, 6);
                }
                GradientBlurImageView gradientBlurImageView11 = this.blurMaskView;
                if (gradientBlurImageView11 != null) {
                    GradientBlurImageView.hideBlurMask$default(gradientBlurImageView11, false, 0.0f, 6);
                    return;
                }
                return;
            }
            if (i2 == 5) {
                showColorMask$default(this, true, 0L, 6);
                GradientBlurImageView gradientBlurImageView12 = this.blurMaskView;
                if (gradientBlurImageView12 != null) {
                    GradientBlurImageView.hideBlurMask$default(gradientBlurImageView12, true, 0.0f, 6);
                    return;
                }
                return;
            }
            GradientColorImageView gradientColorImageView9 = this.colorMaskView;
            if (gradientColorImageView9 != null) {
                GradientColorImageView.hideColorMask$default(gradientColorImageView9, false, 0.0f, 6);
            }
            GradientBlurImageView gradientBlurImageView13 = this.blurMaskView;
            if (gradientBlurImageView13 != null) {
                GradientBlurImageView.hideBlurMask$default(gradientBlurImageView13, false, 0.0f, 6);
                return;
            }
            return;
        }
        if (i2 == 1) {
            GradientColorImageView gradientColorImageView10 = this.colorMaskView;
            if (gradientColorImageView10 != null) {
                GradientColorImageView.hideColorMask$default(gradientColorImageView10, false, 0.0f, 6);
            }
            GradientBlurImageView gradientBlurImageView14 = this.blurMaskView;
            if (gradientBlurImageView14 != null) {
                GradientBlurImageView.hideBlurMask$default(gradientBlurImageView14, false, 0.0f, 6);
                return;
            }
            return;
        }
        if (i2 == 2) {
            showColorMask$default(this, true, 250L, 4);
            showBlurMask$default(this, true, 250L, 4);
            return;
        }
        if (i2 == 3) {
            GradientColorImageView gradientColorImageView11 = this.colorMaskView;
            if (gradientColorImageView11 != null) {
                GradientColorImageView.hideColorMask$default(gradientColorImageView11, false, 0.0f, 6);
            }
            GradientBlurImageView gradientBlurImageView15 = this.blurMaskView;
            if (gradientBlurImageView15 != null) {
                GradientBlurImageView.hideBlurMask$default(gradientBlurImageView15, false, 0.0f, 6);
                return;
            }
            return;
        }
        if (i2 == 5) {
            showColorMask$default(this, false, 0L, 6);
            GradientBlurImageView gradientBlurImageView16 = this.blurMaskView;
            if (gradientBlurImageView16 != null) {
                GradientBlurImageView.hideBlurMask$default(gradientBlurImageView16, false, 0.0f, 6);
                return;
            }
            return;
        }
        GradientColorImageView gradientColorImageView12 = this.colorMaskView;
        if (gradientColorImageView12 != null) {
            GradientColorImageView.hideColorMask$default(gradientColorImageView12, false, 0.0f, 6);
        }
        GradientBlurImageView gradientBlurImageView17 = this.blurMaskView;
        if (gradientBlurImageView17 != null) {
            GradientBlurImageView.hideBlurMask$default(gradientBlurImageView17, false, 0.0f, 6);
        }
    }

    public final void updateBlurMaskShowingState(boolean z) {
        GradientBlurImageView gradientBlurImageView = this.blurMaskView;
        if (gradientBlurImageView != null) {
            GradientBlurImageView.hideBlurMask$default(gradientBlurImageView, z, 0.0f, 6);
        }
    }

    public final void updateColorMaskShowingState(boolean z) {
        GradientColorImageView gradientColorImageView = this.colorMaskView;
        if (gradientColorImageView != null) {
            GradientColorImageView.hideColorMask$default(gradientColorImageView, z, 0.0f, 6);
        }
    }

    public OplusKeyguardGradientMaskView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ OplusKeyguardGradientMaskView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public OplusKeyguardGradientMaskView(Context context) {
        this(context, null, 0, 6, null);
    }
}
