package com.android.systemui;

import android.content.Context;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.PathParser;
import java.util.ArrayList;
import java.util.List;
import kotlin.math.MathKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CameraProtectionLoaderImpl implements CameraProtectionLoader {
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        CameraProtectionLoaderImpl create(Context context);
    }

    public CameraProtectionLoaderImpl(Context context) {
        this.context = context;
    }

    public final CameraProtectionInfo loadCameraProtectionInfo(int i, int i2, int i3, int i4) {
        String string = this.context.getString(i);
        if (string.length() == 0) {
            return null;
        }
        String string2 = this.context.getString(i2);
        try {
            Path pathCreatePathFromPathData = PathParser.createPathFromPathData(StringsKt__StringsKt.trim(this.context.getString(i3)).toString());
            pathCreatePathFromPathData.getClass();
            RectF rectF = new RectF();
            pathCreatePathFromPathData.computeBounds(rectF);
            return new CameraProtectionInfo(string, string2, pathCreatePathFromPathData, new Rect(MathKt.roundToInt(rectF.left), MathKt.roundToInt(rectF.top), MathKt.roundToInt(rectF.right), MathKt.roundToInt(rectF.bottom)), this.context.getString(i4));
        } catch (Throwable th) {
            throw new IllegalArgumentException("Invalid protection path", th);
        }
    }

    @Override // com.android.systemui.CameraProtectionLoader
    public List<CameraProtectionInfo> loadCameraProtectionInfoList() {
        ArrayList arrayList = new ArrayList();
        CameraProtectionInfo cameraProtectionInfoLoadCameraProtectionInfo = loadCameraProtectionInfo(R.string.config_protectedCameraId, R.string.config_protectedPhysicalCameraId, R.string.config_frontBuiltInDisplayCutoutProtection, R.string.config_protectedScreenUniqueId);
        if (cameraProtectionInfoLoadCameraProtectionInfo != null) {
            arrayList.add(cameraProtectionInfoLoadCameraProtectionInfo);
        }
        CameraProtectionInfo cameraProtectionInfoLoadCameraProtectionInfo2 = loadCameraProtectionInfo(R.string.config_protectedInnerCameraId, R.string.config_protectedInnerPhysicalCameraId, R.string.config_innerBuiltInDisplayCutoutProtection, R.string.config_protectedInnerScreenUniqueId);
        if (cameraProtectionInfoLoadCameraProtectionInfo2 != null) {
            arrayList.add(cameraProtectionInfoLoadCameraProtectionInfo2);
        }
        return arrayList;
    }
}
