package com.oplus.systemui.statusbar.corner;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.android.systemui.ScreenDecorations;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.bluetooth.qsdialog.DeviceItem$$ExternalSyntheticOutline0;
import com.android.systemui.decor.CutoutDecorProviderFactory;
import com.android.systemui.decor.DecorProvider;
import com.android.systemui.decor.FaceScanningProviderFactoryKt;
import com.android.systemui.decor.RoundedCornerResDelegate;
import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.oplus.systemui.statusbar.util.OplusStatusBarUtils;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.StatusBarFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusCutoutDecorProviderFactory extends CutoutDecorProviderFactory {
    private final Context context;
    private final Display display;
    private final Resources res;
    private final RoundedCornerResDelegate roundedCornerResDelegate;

    public OplusCutoutDecorProviderFactory(Context context, Resources resources, Display display, RoundedCornerResDelegate roundedCornerResDelegate) {
        super(resources, display);
        this.context = context;
        this.res = resources;
        this.display = display;
        this.roundedCornerResDelegate = roundedCornerResDelegate;
    }

    @Override // com.android.systemui.decor.CutoutDecorProviderFactory, com.android.systemui.decor.DecorProviderFactory
    public boolean getHasProviders() {
        Display display = this.display;
        if (display != null) {
            display.getDisplayInfo(getDisplayInfo());
        } else {
            Log.w("OplusCutoutDecorProviderFactory", "display is null, can't update displayInfo");
        }
        String uniqueId = this.roundedCornerResDelegate.getUniqueId();
        if (uniqueId == null) {
            uniqueId = getDisplayInfo().uniqueId;
        }
        boolean zIsOplusDisplaySoftRoundedCornerEnabled = ScreenDecorations.isOplusDisplaySoftRoundedCornerEnabled(this.res, uniqueId);
        boolean fillBuiltInDisplayCutout = DisplayCutout.getFillBuiltInDisplayCutout(this.res, uniqueId);
        boolean zShouldUseLargeFoldConfig = DeviceUtil.shouldUseLargeFoldConfig(this.res);
        FeatureOption.INSTANCE.getClass();
        boolean zIsCenterHole = (FeatureOption.isLargeScreenFolding() && zShouldUseLargeFoldConfig) ? OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusScreenDecorationsEx().isCenterHole(getDisplayInfo()) : OplusStatusBarUtils.isCenterHole();
        boolean z = false;
        boolean z2 = FeatureOption.isEarScreen() && !(OplusStatusBarUtils.getScreenHoleHeight(this.context) > 0);
        boolean z3 = fillBuiltInDisplayCutout && zIsCenterHole;
        if (z2 || z3) {
            StatusBarFeatureOption.INSTANCE.getClass();
            if (StatusBarFeatureOption.isRoundCornerSupport() && zIsOplusDisplaySoftRoundedCornerEnabled) {
                z = true;
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
            String str = getDisplayInfo().uniqueId;
            String uniqueId2 = this.roundedCornerResDelegate.getUniqueId();
            StatusBarFeatureOption.INSTANCE.getClass();
            boolean zIsRoundCornerSupport = StatusBarFeatureOption.isRoundCornerSupport();
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("cutoutView will be visible: shouldFillCutout=", ", useLargeFoldConfig=", ", isCenterHole=", fillBuiltInDisplayCutout, zShouldUseLargeFoldConfig);
            DeviceItem$$ExternalSyntheticOutline0.m(", displayInfo.uniqueId: ", str, " displayInfo.uniqueId=", sbM, zIsCenterHole);
            DeviceSettingItem$$ExternalSyntheticOutline0.m(uniqueId2, " isRoundCornerSupport=", " isOplusDisplayEnabled=", sbM, zIsRoundCornerSupport);
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("OplusCutoutDecorProviderFactory-->", "SystemUi--Common", sbM, zIsOplusDisplaySoftRoundedCornerEnabled);
        }
        return z;
    }

    @Override // com.android.systemui.decor.CutoutDecorProviderFactory, com.android.systemui.decor.DecorProviderFactory
    public List<DecorProvider> getProviders() {
        List<Integer> boundBaseOnCurrentRotation;
        if (!getHasProviders()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_COMMON)) {
                Log.d("SystemUi--Common", "OplusCutoutDecorProviderFactory-->cutoutView will be not visible");
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        DisplayCutout displayCutout = getDisplayInfo().displayCutout;
        if (displayCutout != null && (boundBaseOnCurrentRotation = FaceScanningProviderFactoryKt.getBoundBaseOnCurrentRotation(displayCutout)) != null) {
            Iterator<Integer> it = boundBaseOnCurrentRotation.iterator();
            while (it.hasNext()) {
                arrayList.add(new OplusCutoutDecorProviderImpl(FaceScanningProviderFactoryKt.baseOnRotation0(it.next().intValue(), getDisplayInfo().rotation), this.roundedCornerResDelegate));
            }
        }
        return arrayList;
    }
}
