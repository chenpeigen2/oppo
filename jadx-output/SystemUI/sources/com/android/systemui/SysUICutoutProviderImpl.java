package com.android.systemui;

import android.content.Context;
import android.graphics.Rect;
import android.util.RotationUtils;
import android.view.Display;
import android.view.DisplayCutout;
import com.android.systemui.display.DisplayExtensionsKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SysUICutoutProviderImpl implements SysUICutoutProvider {
    private final Lazy cameraProtectionList$delegate;
    private final CameraProtectionLoader cameraProtectionLoader;
    private final Context context;

    public SysUICutoutProviderImpl(Context context, CameraProtectionLoader cameraProtectionLoader) {
        this.context = context;
        this.cameraProtectionLoader = cameraProtectionLoader;
        SysUICutoutProviderImpl$$ExternalSyntheticLambda0 sysUICutoutProviderImpl$$ExternalSyntheticLambda0 = new SysUICutoutProviderImpl$$ExternalSyntheticLambda0();
        sysUICutoutProviderImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.cameraProtectionList$delegate = LazyKt__LazyJVMKt.lazy(sysUICutoutProviderImpl$$ExternalSyntheticLambda0);
    }

    private final List<CameraProtectionInfo> getCameraProtectionList() {
        return (List) this.cameraProtectionList$delegate.getValue();
    }

    @Override // com.android.systemui.SysUICutoutProvider
    public SysUICutoutInformation cutoutInfoForCurrentDisplayAndRotation() {
        Object next;
        Display display = this.context.getDisplay();
        DisplayCutout cutout = display.getCutout();
        CameraProtectionInfo cameraProtectionInfoCopy = null;
        if (cutout == null) {
            return null;
        }
        String uniqueId = display.getUniqueId();
        if (uniqueId != null && uniqueId.length() != 0) {
            Iterator<T> it = getCameraProtectionList().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(((CameraProtectionInfo) next).getDisplayUniqueId(), uniqueId)) {
                    break;
                }
            }
            CameraProtectionInfo cameraProtectionInfo = (CameraProtectionInfo) next;
            if (cameraProtectionInfo != null) {
                Rect bounds = cameraProtectionInfo.getBounds();
                Rect naturalBounds = DisplayExtensionsKt.getNaturalBounds(display);
                Rect rect = new Rect(bounds);
                RotationUtils.rotateBounds(rect, naturalBounds.width(), naturalBounds.height(), display.getRotation());
                cameraProtectionInfoCopy = cameraProtectionInfo.copy(cameraProtectionInfo.logicalCameraId, cameraProtectionInfo.physicalCameraId, cameraProtectionInfo.cutoutProtectionPath, rect, cameraProtectionInfo.displayUniqueId);
            }
        }
        return new SysUICutoutInformation(cutout, cameraProtectionInfoCopy);
    }
}
