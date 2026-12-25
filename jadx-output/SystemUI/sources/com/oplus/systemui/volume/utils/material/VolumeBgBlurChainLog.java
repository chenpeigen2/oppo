package com.oplus.systemui.volume.utils.material;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioSystem;
import android.os.SystemProperties;
import android.util.Log;
import android.view.View;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.internal.graphics.drawable.BackgroundBlurDrawable;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.android.systemui.bluetooth.qsdialog.DeviceItem$$ExternalSyntheticOutline0;
import com.oplus.systemui.volume.OplusVolumeSeekBar;
import com.oplus.systemui.volume.view.OplusVolumeRow;
import com.oplus.systemui.volume.view.OplusVolumeSettingsButton;
import com.oplus.systemui.volume.view.OplusVolumeSideAccessoryButton;
import com.oplusos.systemui.common.blurability.ViewBlurProxy;
import com.oplusos.systemui.common.blurability.drawable.AutoBlurDrawable;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class VolumeBgBlurChainLog {
    public static final VolumeBgBlurChainLog INSTANCE = new VolumeBgBlurChainLog();
    public static final String KEYWORD = "VolBgBlurChain";
    private static final String PROP_ENABLED = "persist.debug.volume.bg_blur_log";
    public static final String SURFACE_ACCESSORY = "ACCESSORY";
    public static final String SURFACE_BAR = "BAR";
    public static final String SURFACE_BAR_PROGRESS = "BAR_PROGRESS";
    public static final String SURFACE_CAPTURE = "CAPTURE";
    public static final String SURFACE_ENGINE = "ENGINE";
    public static final String SURFACE_PANEL = "PANEL";
    public static final String SURFACE_SETTINGS = "SETTINGS";
    private static final String TAG = "VolumeBgBlurChain";

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class Phase {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Phase[] $VALUES;
        public static final Phase CREATE;
        public static final Phase RELEASE;
        public static final Phase USE;

        static {
            Phase phase = new Phase("CREATE", 0);
            CREATE = phase;
            Phase phase2 = new Phase("USE", 1);
            USE = phase2;
            Phase phase3 = new Phase("RELEASE", 2);
            RELEASE = phase3;
            Phase[] phaseArr = {phase, phase2, phase3};
            $VALUES = phaseArr;
            $ENTRIES = EnumEntriesKt.enumEntries(phaseArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Phase valueOf(String str) {
            return (Phase) Enum.valueOf(Phase.class, str);
        }

        public static Phase[] values() {
            return (Phase[]) $VALUES.clone();
        }
    }

    public static final void debug(String str, String str2) {
        if (SystemProperties.getBoolean(PROP_ENABLED, false)) {
            Log.d("SystemUi--Volume", str + LogUtil.SEPARATOR + str2);
        }
    }

    public static final String describeBar(View view) {
        OplusVolumeRow oplusVolumeRowFindTaggedVolumeRow;
        if (view == null || (oplusVolumeRowFindTaggedVolumeRow = VolumeBgBlurHostKt.findTaggedVolumeRow(view)) == null) {
            return "bar=-";
        }
        StringBuilder sb = new StringBuilder(KeyguardLogger$$ExternalSyntheticOutline0.m("bar=", AudioSystem.streamToString(oplusVolumeRowFindTaggedVolumeRow.getStream()), " stream=", oplusVolumeRowFindTaggedVolumeRow.getStream()));
        if (oplusVolumeRowFindTaggedVolumeRow.isMultiMediaVolume) {
            String mediaPackageName = oplusVolumeRowFindTaggedVolumeRow.getMediaPackageName();
            if (mediaPackageName.length() == 0) {
                mediaPackageName = "-";
            }
            sb.append(" app=" + ((Object) mediaPackageName) + " uid=" + oplusVolumeRowFindTaggedVolumeRow.getUid() + " player=" + oplusVolumeRowFindTaggedVolumeRow.getPlayerId());
        }
        return sb.toString();
    }

    public static final String describeBlur(Drawable drawable) {
        if (drawable == null) {
            return "blur=null";
        }
        String simpleName = drawable.getClass().getSimpleName();
        AutoBlurDrawable autoBlurDrawableFindAutoBlurDrawable = OplusVolumeBlurDrawableFinder.findAutoBlurDrawable(drawable);
        if (autoBlurDrawableFindAutoBlurDrawable == null) {
            BackgroundBlurDrawable backgroundBlurDrawableFindBackgroundBlurDrawable = OplusVolumeBlurDrawableFinder.findBackgroundBlurDrawable(drawable);
            if (backgroundBlurDrawableFindBackgroundBlurDrawable == null) {
                return "blur=solid/".concat(simpleName);
            }
            INSTANCE.getClass();
            return CursorUtil$$ExternalSyntheticOutline0.m("blur=ViewRoot/", simpleName, " windowBlur=", Integer.toHexString(System.identityHashCode(backgroundBlurDrawableFindBackgroundBlurDrawable)));
        }
        ViewBlurProxy viewBlurProxy = autoBlurDrawableFindAutoBlurDrawable.getViewBlurProxy();
        ViewBlurProxy.BlurType blurType = viewBlurProxy.getBlurType();
        boolean z = viewBlurProxy.getCachePlatformStaticBlurDrawable() != null;
        String strDescribeRegion = describeRegion(viewBlurProxy.getBlurConfig().getCaptureRegion());
        INSTANCE.getClass();
        String hexString = Integer.toHexString(System.identityHashCode(autoBlurDrawableFindAutoBlurDrawable));
        float blurAmount = viewBlurProxy.getBlurAmount();
        boolean blurEnabled = viewBlurProxy.getBlurEnabled();
        int blurRadius = viewBlurProxy.getBlurConfig().getBlurRadius();
        StringBuilder sb = new StringBuilder("blur=AutoBlur/");
        sb.append(hexString);
        sb.append(" type=");
        sb.append(blurType);
        sb.append(" amount=");
        sb.append(blurAmount);
        sb.append(" enabled=");
        sb.append(blurEnabled);
        sb.append(" hasStatic=");
        PromptIconState$$ExternalSyntheticOutline0.m(blurRadius, " radius=", " region=", sb, z);
        return Fragment$5$$ExternalSyntheticOutline0.m(strDescribeRegion, " wrapper=", simpleName, sb);
    }

    public static final String describeHost(View view) {
        if (view == null) {
            return "host=null|bar=-";
        }
        String simpleName = view.getClass().getSimpleName();
        String hexString = Integer.toHexString(System.identityHashCode(view));
        int width = view.getWidth();
        int height = view.getHeight();
        boolean zIsAttachedToWindow = view.isAttachedToWindow();
        VolumeBgBlurChainLog volumeBgBlurChainLog = INSTANCE;
        int visibility = view.getVisibility();
        volumeBgBlurChainLog.getClass();
        String strValueOf = visibility != 0 ? visibility != 4 ? visibility != 8 ? String.valueOf(visibility) : "GONE" : "INVISIBLE" : "VISIBLE";
        String strDescribeBar = describeBar(view);
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("host=", simpleName, "@", hexString, " w=");
        RectList$$ExternalSyntheticOutline0.m(width, height, " h=", " attached=", sbM);
        DeviceItem$$ExternalSyntheticOutline0.m(" vis=", strValueOf, "|", sbM, zIsAttachedToWindow);
        sbM.append(strDescribeBar);
        return sbM.toString();
    }

    public static final String describeRegion(Rect rect) {
        return rect == null ? "null" : rect.isEmpty() ? "FULLSCREEN" : rect.toShortString();
    }

    public static final void log(Phase phase, String str, View view, String str2, String str3, Drawable drawable) {
        if (SystemProperties.getBoolean(PROP_ENABLED, false)) {
            String strDescribeHost = describeHost(view);
            if (drawable == null) {
                drawable = view != null ? view.getBackground() : null;
            }
            String strDescribeBlur = describeBlur(drawable);
            String strConcat = str3.length() == 0 ? "" : "|".concat(str3);
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("VolumeBgBlurChain-->VolBgBlurChain|", phase.name(), "|api=", str, "|surface=");
            ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str2, "|", strDescribeHost, "|");
            sbM.append(strDescribeBlur);
            sbM.append(strConcat);
            Log.d("SystemUi--Volume", sbM.toString());
        }
    }

    public static /* synthetic */ void log$default(Phase phase, String str, View view, String str2, String str3, int i) {
        if ((i & 4) != 0) {
            view = null;
        }
        log(phase, str, view, (i & 8) != 0 ? "" : str2, (i & 16) != 0 ? "" : str3, null);
    }

    public static final String surfaceOf(View view) {
        return view instanceof OplusVolumeSeekBar ? SURFACE_BAR : view instanceof OplusVolumeSideAccessoryButton ? SURFACE_ACCESSORY : view instanceof OplusVolumeSettingsButton ? SURFACE_SETTINGS : view == null ? "" : "HOST";
    }

    public static final void log(Phase phase, String str, View view) {
        log$default(phase, str, view, null, null, 56);
    }

    public static final void log(Phase phase, String str, View view, String str2) {
        log$default(phase, str, view, str2, null, 48);
    }

    public static final void log(Phase phase, String str, View view, String str2, String str3) {
        log$default(phase, str, view, str2, str3, 32);
    }

    public static final void log(Phase phase, String str) {
        log$default(phase, str, null, null, null, 60);
    }
}
