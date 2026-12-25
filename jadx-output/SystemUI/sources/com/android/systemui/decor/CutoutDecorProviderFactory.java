package com.android.systemui.decor;

import android.content.res.Resources;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.DisplayInfo;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public class CutoutDecorProviderFactory implements DecorProviderFactory {
    private final Display display;
    private final DisplayInfo displayInfo = new DisplayInfo();
    private final Resources res;

    public CutoutDecorProviderFactory(Resources resources, Display display) {
        this.res = resources;
        this.display = display;
    }

    public final DisplayInfo getDisplayInfo() {
        return this.displayInfo;
    }

    @Override // com.android.systemui.decor.DecorProviderFactory
    public boolean getHasProviders() {
        Display display = this.display;
        if (display != null) {
            display.getDisplayInfo(this.displayInfo);
        } else {
            Log.w("CutoutDecorProviderFactory", "display is null, can't update displayInfo");
        }
        return DisplayCutout.getFillBuiltInDisplayCutout(this.res, this.displayInfo.uniqueId);
    }

    @Override // com.android.systemui.decor.DecorProviderFactory
    public List<DecorProvider> getProviders() {
        List<Integer> boundBaseOnCurrentRotation;
        if (!getHasProviders()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        DisplayCutout displayCutout = this.displayInfo.displayCutout;
        if (displayCutout != null && (boundBaseOnCurrentRotation = FaceScanningProviderFactoryKt.getBoundBaseOnCurrentRotation(displayCutout)) != null) {
            Iterator<Integer> it = boundBaseOnCurrentRotation.iterator();
            while (it.hasNext()) {
                int iBaseOnRotation0 = FaceScanningProviderFactoryKt.baseOnRotation0(it.next().intValue(), this.displayInfo.rotation);
                CutoutDecorProviderImpl cutoutDecorProviderImpl = new CutoutDecorProviderImpl();
                cutoutDecorProviderImpl.alignedBound = iBaseOnRotation0;
                int alignedBound = cutoutDecorProviderImpl.getAlignedBound();
                cutoutDecorProviderImpl.viewId = alignedBound != 0 ? alignedBound != 1 ? alignedBound != 2 ? R.id.display_cutout_bottom : R.id.display_cutout_right : R.id.display_cutout : R.id.display_cutout_left;
                VarHandle.storeStoreFence();
                arrayList.add(cutoutDecorProviderImpl);
            }
        }
        return arrayList;
    }
}
