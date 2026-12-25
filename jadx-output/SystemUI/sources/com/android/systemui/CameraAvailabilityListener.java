package com.android.systemui;

import android.content.Context;
import android.graphics.Path;
import android.graphics.Rect;
import android.hardware.camera2.CameraManager;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import com.android.systemui.CameraAvailabilityListener;
import com.android.systemui.ScreenDecorations;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class CameraAvailabilityListener {
    public static final Factory Factory = new Factory();
    private CameraProtectionInfo activeProtectionInfo;
    private final CameraManager cameraManager;
    private final List<CameraProtectionInfo> cameraProtectionInfoList;
    private final Set<String> excludedPackageIds;
    private final Executor executor;
    private OpenCameraInfo openCamera;
    private final Set<String> unavailablePhysicalCameras = new LinkedHashSet();
    private final List<CameraTransitionCallback> listeners = new ArrayList();
    private final CameraManager.AvailabilityCallback availabilityCallback = new CameraManager.AvailabilityCallback() { // from class: com.android.systemui.CameraAvailabilityListener$availabilityCallback$1
        public final void onCameraClosed(String str) {
            this.this$0.openCamera = null;
            CameraProtectionInfo cameraProtectionInfo = this.this$0.activeProtectionInfo;
            if (Intrinsics.areEqual(cameraProtectionInfo != null ? cameraProtectionInfo.getLogicalCameraId() : null, str)) {
                CameraAvailabilityListener.access$notifyCameraInactive(this.this$0);
            }
            this.this$0.activeProtectionInfo = null;
        }

        public final void onCameraOpened(String str, String str2) {
            Object next;
            this.this$0.openCamera = new CameraAvailabilityListener.OpenCameraInfo(str, str2);
            if (this.this$0.excludedPackageIds.contains(str2)) {
                return;
            }
            List list = this.this$0.cameraProtectionInfoList;
            CameraAvailabilityListener cameraAvailabilityListener = this.this$0;
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                CameraProtectionInfo cameraProtectionInfo = (CameraProtectionInfo) next;
                if (Intrinsics.areEqual(str, cameraProtectionInfo.getLogicalCameraId()) && !CollectionsKt___CollectionsKt.contains(cameraAvailabilityListener.unavailablePhysicalCameras, cameraProtectionInfo.getPhysicalCameraId())) {
                    break;
                }
            }
            CameraProtectionInfo cameraProtectionInfo2 = (CameraProtectionInfo) next;
            if (cameraProtectionInfo2 != null) {
                this.this$0.activeProtectionInfo = cameraProtectionInfo2;
                this.this$0.notifyCameraActive(cameraProtectionInfo2);
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public final void onPhysicalCameraAvailable(String str, String str2) {
            Object next;
            this.this$0.unavailablePhysicalCameras.remove(str2);
            CameraAvailabilityListener.OpenCameraInfo openCameraInfo = this.this$0.openCamera;
            if (openCameraInfo != null && Intrinsics.areEqual(openCameraInfo.getLogicalCameraId(), str)) {
                if (this.this$0.excludedPackageIds.contains(openCameraInfo.getPackageId())) {
                    return;
                }
                Iterator it = this.this$0.cameraProtectionInfoList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    CameraProtectionInfo cameraProtectionInfo = (CameraProtectionInfo) next;
                    if (Intrinsics.areEqual(cameraProtectionInfo.getLogicalCameraId(), str) && Intrinsics.areEqual(cameraProtectionInfo.getPhysicalCameraId(), str2)) {
                        break;
                    }
                }
                CameraProtectionInfo cameraProtectionInfo2 = (CameraProtectionInfo) next;
                if (cameraProtectionInfo2 != null) {
                    this.this$0.activeProtectionInfo = cameraProtectionInfo2;
                    this.this$0.notifyCameraActive(cameraProtectionInfo2);
                }
            }
        }

        @Override // android.hardware.camera2.CameraManager.AvailabilityCallback
        public final void onPhysicalCameraUnavailable(String str, String str2) {
            this.this$0.unavailablePhysicalCameras.add(str2);
            CameraProtectionInfo cameraProtectionInfo = this.this$0.activeProtectionInfo;
            if (cameraProtectionInfo != null && Intrinsics.areEqual(cameraProtectionInfo.getLogicalCameraId(), str) && Intrinsics.areEqual(cameraProtectionInfo.getPhysicalCameraId(), str2)) {
                this.this$0.activeProtectionInfo = null;
                CameraAvailabilityListener.access$notifyCameraInactive(this.this$0);
            }
        }
    };

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface CameraTransitionCallback {
        void onApplyCameraProtection(Path path, Rect rect);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory {
        public final CameraAvailabilityListener build(Context context, Executor executor, CameraProtectionLoader cameraProtectionLoader) {
            return new CameraAvailabilityListener((CameraManager) context.getSystemService("camera"), cameraProtectionLoader.loadCameraProtectionInfoList(), context.getResources().getString(R.string.config_cameraProtectionExcludedPackages), executor);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class OpenCameraInfo {
        private final String logicalCameraId;
        private final String packageId;

        public OpenCameraInfo(String str, String str2) {
            this.logicalCameraId = str;
            this.packageId = str2;
        }

        public final String component1() {
            return this.logicalCameraId;
        }

        public final String component2() {
            return this.packageId;
        }

        public final OpenCameraInfo copy(String str, String str2) {
            return new OpenCameraInfo(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OpenCameraInfo)) {
                return false;
            }
            OpenCameraInfo openCameraInfo = (OpenCameraInfo) obj;
            return Intrinsics.areEqual(this.logicalCameraId, openCameraInfo.logicalCameraId) && Intrinsics.areEqual(this.packageId, openCameraInfo.packageId);
        }

        public final String getLogicalCameraId() {
            return this.logicalCameraId;
        }

        public final String getPackageId() {
            return this.packageId;
        }

        public final int hashCode() {
            return this.packageId.hashCode() + (this.logicalCameraId.hashCode() * 31);
        }

        public String toString() {
            return CarZone$$ExternalSyntheticOutline0.m("OpenCameraInfo(logicalCameraId=", this.logicalCameraId, ", packageId=", this.packageId, ")");
        }
    }

    public CameraAvailabilityListener(CameraManager cameraManager, List<CameraProtectionInfo> list, String str, Executor executor) {
        this.cameraManager = cameraManager;
        this.cameraProtectionInfoList = list;
        this.executor = executor;
        this.excludedPackageIds = CollectionsKt___CollectionsKt.toSet(StringsKt__StringsKt.split$default(str, new String[]{","}, 0, 6));
    }

    public static final void access$notifyCameraInactive(CameraAvailabilityListener cameraAvailabilityListener) {
        Iterator<T> it = cameraAvailabilityListener.listeners.iterator();
        while (it.hasNext()) {
            ScreenDecorations screenDecorations = ((ScreenDecorations.AnonymousClass1) ((CameraTransitionCallback) it.next())).this$0;
            screenDecorations.mLogger.cameraProtectionEvent("onHideCameraProtection");
            screenDecorations.hideCameraProtection();
        }
    }

    public final void addTransitionCallback(CameraTransitionCallback cameraTransitionCallback) {
        this.listeners.add(cameraTransitionCallback);
    }

    public final void debugFaceAuth(int i) {
        List<CameraProtectionInfo> list = this.cameraProtectionInfoList;
        CameraProtectionInfo cameraProtectionInfo = list != null ? (CameraProtectionInfo) CollectionsKt___CollectionsKt.getOrNull(list, i) : null;
        if (cameraProtectionInfo != null) {
            notifyCameraActive(cameraProtectionInfo);
        }
    }

    public final void notifyCameraActive(CameraProtectionInfo cameraProtectionInfo) {
        Iterator<T> it = this.listeners.iterator();
        while (it.hasNext()) {
            ((ScreenDecorations.AnonymousClass1) ((CameraTransitionCallback) it.next())).onApplyCameraProtection(cameraProtectionInfo.getCutoutProtectionPath(), cameraProtectionInfo.getBounds());
        }
    }

    public final void removeTransitionCallback(CameraTransitionCallback cameraTransitionCallback) {
        this.listeners.remove(cameraTransitionCallback);
    }

    public final void startListening() {
        this.cameraManager.registerAvailabilityCallback(this.executor, this.availabilityCallback);
    }
}
