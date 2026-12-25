package com.oplus.systemui.volume.utils.material;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.view.View;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import com.android.internal.graphics.drawable.BackgroundBlurDrawable;
import com.android.systemui.R;
import com.oplus.graphics.OplusBlurParam;
import com.oplus.systemui.volume.OplusVolumeSeekBar;
import com.oplus.systemui.volume.utils.material.VolumeMaterialCapability;
import com.oplus.view.ViewRootManager;
import com.oplusos.systemui.common.blurability.BlurConfig;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import com.oplusos.systemui.common.blurability.screenshot.StaticBlurManager;
import com.oplusos.systemui.common.util.GlobalActionsUtils;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VolumeSurfaceFactory {
    public static final VolumeSurfaceFactory INSTANCE = new VolumeSurfaceFactory();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VolumeSurfaceKind.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                VolumeSurfaceKind volumeSurfaceKind = VolumeSurfaceKind.BAR_BACKGROUND;
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                VolumeSurfaceKind volumeSurfaceKind2 = VolumeSurfaceKind.BAR_BACKGROUND;
                iArr[3] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                VolumeSurfaceKind volumeSurfaceKind3 = VolumeSurfaceKind.BAR_BACKGROUND;
                iArr[1] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[VolumeMaterialCapability.PaintBackend.values().length];
            try {
                iArr2[0] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                VolumeMaterialCapability.PaintBackend paintBackend = VolumeMaterialCapability.PaintBackend.THEME_RES;
                iArr2[1] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                VolumeMaterialCapability.PaintBackend paintBackend2 = VolumeMaterialCapability.PaintBackend.THEME_RES;
                iArr2[2] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                VolumeMaterialCapability.PaintBackend paintBackend3 = VolumeMaterialCapability.PaintBackend.THEME_RES;
                iArr2[3] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static Drawable solidFor(VolumeSurfaceKind volumeSurfaceKind, Context context, VolumeCornerSpec volumeCornerSpec) {
        int iOrdinal = volumeSurfaceKind.ordinal();
        if (iOrdinal == 0) {
            Drawable drawable = context.getDrawable(R.drawable.systemui_icon_volume_seekbar_bg);
            if (drawable != null) {
                return drawable;
            }
            Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
            return null;
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? solidShape(volumeCornerSpec.getCornerRadius(), context.getColor(R.color.oplus_volume_dialog_seekbar_background)) : solidShape(volumeCornerSpec.getCornerRadius(), context.getColor(R.color.oplus_volume_settings_coui_background));
        }
        Drawable drawable2 = context.getDrawable(R.drawable.systemui_icon_volume_app_adjust_bg_os17);
        if (drawable2 != null) {
            return drawable2;
        }
        Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
        return null;
    }

    public static Drawable solidShape(float f, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(f);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }

    public final Drawable createBackground(CreateRequest createRequest) {
        Drawable drawableCreateContent = createContent(createRequest);
        int iOrdinal = createRequest.getKind().ordinal();
        return (iOrdinal == 0 || iOrdinal == 2 || iOrdinal == 3) ? new OplusVolumeBackgroundWrapper(drawableCreateContent) : drawableCreateContent;
    }

    public final Drawable createContent(CreateRequest createRequest) {
        Drawable drawable;
        int iOrdinal = createRequest.getCapability().getPaintBackend().ordinal();
        StaticBlurManager staticBlurManager = null;
        if (iOrdinal == 0) {
            int iOrdinal2 = createRequest.getKind().ordinal();
            if (iOrdinal2 == 0) {
                Drawable drawable2 = createRequest.getContext().getDrawable(R.drawable.systemui_icon_volume_seekbar_bg);
                if (drawable2 != null) {
                    return drawable2;
                }
                Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
                return null;
            }
            if (iOrdinal2 != 2) {
                if (iOrdinal2 != 3) {
                    return solidFor(createRequest.getKind(), createRequest.getContext(), createRequest.getCorner());
                }
                createRequest.getContext();
                return solidShape(createRequest.getCorner().getCornerRadius(), createRequest.getContext().getColor(R.color.oplus_volume_settings_coui_background));
            }
            Drawable drawable3 = createRequest.getContext().getDrawable(R.drawable.systemui_icon_volume_app_adjust_bg_os17);
            if (drawable3 != null) {
                return drawable3;
            }
            Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
            return null;
        }
        if (iOrdinal == 1) {
            return solidFor(createRequest.getKind(), createRequest.getContext(), createRequest.getCorner());
        }
        if (iOrdinal == 2) {
            int iOrdinal3 = createRequest.getKind().ordinal();
            if (iOrdinal3 == 1 || iOrdinal3 == 3) {
                VolumePlatformBlurParams.INSTANCE.getClass();
            } else {
                VolumePlatformBlurParams volumePlatformBlurParams = VolumePlatformBlurParams.INSTANCE;
                createRequest.getPanelBottomAmount();
                volumePlatformBlurParams.getClass();
            }
            BlurConfig blurConfig = new BlurConfig(230, 0, null, null, null, null, false, null, null, 0, null, 33521662);
            int iOrdinal4 = createRequest.getKind().ordinal();
            if (iOrdinal4 == 1) {
                VolumeBlurConfigWriter volumeBlurConfigWriter = VolumeBlurConfigWriter.INSTANCE;
                Context context = createRequest.getContext();
                VolumeCornerSpec corner = createRequest.getCorner();
                float panelBottomAmount = createRequest.getPanelBottomAmount();
                int width = createRequest.getHost().getWidth();
                int height = createRequest.getHost().getHeight();
                View host = createRequest.getHost();
                OplusVolumeSeekBar oplusVolumeSeekBar = host instanceof OplusVolumeSeekBar ? (OplusVolumeSeekBar) host : null;
                volumeBlurConfigWriter.writeProgressPlatform(blurConfig, context, corner, panelBottomAmount, width, height, oplusVolumeSeekBar != null ? oplusVolumeSeekBar.getPlatformBlurStrokeWidthScale() : 1.0f);
            } else if (iOrdinal4 == 2) {
                VolumeBlurConfigWriter.INSTANCE.writeSideAccessoryPlatform(blurConfig, createRequest.getContext(), createRequest.getCorner(), createRequest.getPanelBottomAmount(), createRequest.getHost());
            } else if (iOrdinal4 != 3) {
                VolumeBlurConfigWriter.INSTANCE.writeBarPlatform(blurConfig, createRequest.getContext(), createRequest.getCorner(), createRequest.getPanelBottomAmount(), createRequest.getHost());
            } else {
                VolumeBlurConfigWriter.INSTANCE.writeSettingsPlatform(blurConfig, createRequest.getContext(), createRequest.getCorner(), createRequest.getHost());
            }
            ViewBlurProxy viewBlurProxy = new ViewBlurProxy(createRequest.getHost(), blurConfig, staticBlurManager, 28);
            viewBlurProxy.setBlurType(ViewBlurProxy.BlurType.BlurTypePlatformStatic.INSTANCE);
            viewBlurProxy.setBlurAmount(1.0f);
            return new AutoBlurDrawable(viewBlurProxy, createSolidPlaceholder(createRequest.getKind(), createRequest.getContext(), createRequest.getCorner()));
        }
        if (iOrdinal != 3) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        int iDp2px = GlobalActionsUtils.dp2px(createRequest.getContext(), 120.0f);
        VolumeSurfaceKind kind = createRequest.getKind();
        int[] iArr = WhenMappings.$EnumSwitchMapping$0;
        float f = iArr[kind.ordinal()] == 1 ? createRequest.getHost().getResources().getFloat(R.dimen.volume_vertical_row_radius_weight_os17) : createRequest.getCorner().getSmoothWeightForViewRoot();
        View viewRootHost = createRequest.getViewRootHost();
        float cornerRadius = createRequest.getCorner().getCornerRadius();
        ViewRootManager viewRootManager = new ViewRootManager(viewRootHost);
        if (iDp2px > 0) {
            viewRootManager.setBlurRadius(iDp2px);
        }
        if (cornerRadius > 0.0f) {
            viewRootManager.setCornerRadius(cornerRadius);
        }
        OplusBlurParam oplusBlurParam = new OplusBlurParam();
        oplusBlurParam.setMaterialParams(0, new float[]{0.0f, 0.0f, 0.0f, 0.0f}, new float[]{0.6f, 0.6f, 0.6f, 0.6f});
        if (f > 0.0f) {
            oplusBlurParam.setSmoothCornerWeight(f);
        }
        viewRootManager.setBlurParams(oplusBlurParam);
        Drawable drawable4 = (BackgroundBlurDrawable) viewRootManager.getBackgroundBlurDrawable();
        if (iArr[createRequest.getKind().ordinal()] == 3) {
            Context context2 = createRequest.getContext();
            float cornerRadius2 = createRequest.getCorner().getCornerRadius();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(cornerRadius2);
            gradientDrawable.setColor(context2.getColor(R.color.oplus_volume_bar_background));
            drawable = gradientDrawable;
        } else {
            Drawable drawable5 = createRequest.getContext().getDrawable(R.drawable.systemui_icon_volume_bar_bg);
            drawable = drawable5;
            if (drawable5 == null) {
                Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
                return null;
            }
        }
        return new LayerDrawable(new Drawable[]{drawable4, drawable});
    }

    public final Drawable createSolidPlaceholder(VolumeSurfaceKind volumeSurfaceKind, Context context, VolumeCornerSpec volumeCornerSpec) {
        int iOrdinal = volumeSurfaceKind.ordinal();
        if (iOrdinal == 1) {
            return solidShape(volumeCornerSpec.getCornerRadius(), context.getColor(R.color.oplus_volume_bar_progress_background));
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? solidShape(volumeCornerSpec.getCornerRadius(), context.getColor(R.color.oplus_volume_dialog_seekbar_background)) : solidShape(volumeCornerSpec.getCornerRadius(), context.getColor(R.color.oplus_volume_settings_coui_background));
        }
        Drawable drawable = context.getDrawable(R.drawable.systemui_icon_volume_app_adjust_bg_os17);
        if (drawable != null) {
            return drawable;
        }
        Path$$ExternalSyntheticBUOutline0.m("Required value was null.");
        return null;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CreateRequest {
        private final VolumeMaterialCapability capability;
        private final Context context;
        private final VolumeCornerSpec corner;
        private final View host;
        private final VolumeSurfaceKind kind;
        public final float panelBottomAmount;
        private final View viewRootHost;

        public CreateRequest(VolumeSurfaceKind volumeSurfaceKind, VolumeMaterialCapability volumeMaterialCapability, Context context, View view, View view2, VolumeCornerSpec volumeCornerSpec, float f) {
            this.kind = volumeSurfaceKind;
            this.capability = volumeMaterialCapability;
            this.context = context;
            this.host = view;
            this.viewRootHost = view2;
            this.corner = volumeCornerSpec;
            this.panelBottomAmount = f;
        }

        public final VolumeSurfaceKind component1() {
            return this.kind;
        }

        public final VolumeMaterialCapability component2() {
            return this.capability;
        }

        public final Context component3() {
            return this.context;
        }

        public final View component4() {
            return this.host;
        }

        public final View component5() {
            return this.viewRootHost;
        }

        public final VolumeCornerSpec component6() {
            return this.corner;
        }

        public final CreateRequest copy(VolumeSurfaceKind volumeSurfaceKind, VolumeMaterialCapability volumeMaterialCapability, Context context, View view, View view2, VolumeCornerSpec volumeCornerSpec, float f) {
            return new CreateRequest(volumeSurfaceKind, volumeMaterialCapability, context, view, view2, volumeCornerSpec, f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CreateRequest)) {
                return false;
            }
            CreateRequest createRequest = (CreateRequest) obj;
            return this.kind == createRequest.kind && Intrinsics.areEqual(this.capability, createRequest.capability) && Intrinsics.areEqual(this.context, createRequest.context) && Intrinsics.areEqual(this.host, createRequest.host) && Intrinsics.areEqual(this.viewRootHost, createRequest.viewRootHost) && Intrinsics.areEqual(this.corner, createRequest.corner) && Float.compare(this.panelBottomAmount, createRequest.panelBottomAmount) == 0;
        }

        public final VolumeMaterialCapability getCapability() {
            return this.capability;
        }

        public final Context getContext() {
            return this.context;
        }

        public final VolumeCornerSpec getCorner() {
            return this.corner;
        }

        public final View getHost() {
            return this.host;
        }

        public final VolumeSurfaceKind getKind() {
            return this.kind;
        }

        public final float getPanelBottomAmount() {
            return this.panelBottomAmount;
        }

        public final View getViewRootHost() {
            return this.viewRootHost;
        }

        public final int hashCode() {
            return Float.hashCode(this.panelBottomAmount) + ((this.corner.hashCode() + ((this.viewRootHost.hashCode() + ((this.host.hashCode() + ((this.context.hashCode() + ((this.capability.hashCode() + (this.kind.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        }

        public String toString() {
            VolumeSurfaceKind volumeSurfaceKind = this.kind;
            VolumeMaterialCapability volumeMaterialCapability = this.capability;
            Context context = this.context;
            View view = this.host;
            View view2 = this.viewRootHost;
            VolumeCornerSpec volumeCornerSpec = this.corner;
            StringBuilder sb = new StringBuilder("CreateRequest(kind=");
            sb.append(volumeSurfaceKind);
            sb.append(", capability=");
            sb.append(volumeMaterialCapability);
            sb.append(", context=");
            sb.append(context);
            sb.append(", host=");
            sb.append(view);
            sb.append(", viewRootHost=");
            sb.append(view2);
            sb.append(", corner=");
            sb.append(volumeCornerSpec);
            sb.append(", panelBottomAmount=");
            return DpCornerSize$$ExternalSyntheticOutline0.m(this.panelBottomAmount, ")", sb);
        }

        public /* synthetic */ CreateRequest(VolumeSurfaceKind volumeSurfaceKind, VolumeMaterialCapability volumeMaterialCapability, Context context, View view, View view2, VolumeCornerSpec volumeCornerSpec, float f, int i) {
            this(volumeSurfaceKind, volumeMaterialCapability, context, view, (i & 16) != 0 ? view : view2, volumeCornerSpec, (i & 64) != 0 ? 0.0f : f);
        }
    }
}
