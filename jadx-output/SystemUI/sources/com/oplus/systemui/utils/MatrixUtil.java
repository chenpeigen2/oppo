package com.oplus.systemui.utils;

import android.graphics.Matrix;
import android.util.Log;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.zoom.common.ZoomParameterHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MatrixUtil {
    public static final MatrixUtil INSTANCE = new MatrixUtil();
    private static final String TAG = "MatrixUtil";

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, android.graphics.Matrix] */
    public static final Matrix stringToMatrix(String str, int i, int i2) {
        Object objM10817constructorimpl;
        Object objM10817constructorimpl2;
        if (str == null || str.length() == 0) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "MatrixUtil-->stringToMatrix matrixString is null or empty, return null");
            }
            return null;
        }
        if (StringsKt__StringsJVMKt.startsWith(str, "Matrix{", false) || StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) "Matrix{", false)) {
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            try {
                List listSplit$default = StringsKt__StringsKt.split$default(StringsKt__StringsJVMKt.replace(StringsKt__StringsJVMKt.replace(StringsKt__StringsJVMKt.replace(str.substring(8, str.length() - 2), "[", ",", false), "]", "", false), " ", "", false), new String[]{","}, 0, 6);
                ?? matrix = new Matrix();
                List list = listSplit$default;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Float.valueOf(Float.parseFloat((String) it.next())));
                }
                matrix.setValues(CollectionsKt___CollectionsKt.toFloatArray(arrayList));
                ref$ObjectRef.element = matrix;
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null && LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("oldStringToMatrix parse matrix fail ", thM10818exceptionOrNullimpl.getMessage(), "MatrixUtil-->", "SystemUi--Keyguard");
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Matrix matrix2 = (Matrix) ref$ObjectRef.element;
                Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("oldStringToMatrix origin matrix str=", str, " matrix= ", matrix2 != null ? matrix2.toShortString() : null, "MatrixUtil-->"));
            }
            return (Matrix) ref$ObjectRef.element;
        }
        List listSplit$default2 = StringsKt__StringsKt.split$default(str, new String[]{","}, 0, 6);
        if (listSplit$default2 == null || listSplit$default2.size() != 9) {
            return null;
        }
        try {
            List list2 = listSplit$default2;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Float.valueOf(Float.parseFloat(StringsKt__StringsKt.trim((String) it2.next()).toString())));
            }
            float[] floatArray = CollectionsKt___CollectionsKt.toFloatArray(arrayList2);
            Matrix matrix3 = new Matrix();
            matrix3.setValues(floatArray);
            int i3 = ZoomParameterHelper.SMALL_SCREEN_HEIGHT_THRESHOLD_DP;
            float f = (i > 0 ? i : 480) / 480.0f;
            if (i2 > 0) {
                i3 = i2;
            }
            matrix3.postScale(f, i3 / 480.0f);
            objM10817constructorimpl2 = Result.m10817constructorimpl(matrix3);
        } catch (Throwable th2) {
            objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM10818exceptionOrNullimpl2 = Result.m10818exceptionOrNullimpl(objM10817constructorimpl2);
        if (thM10818exceptionOrNullimpl2 != null) {
            if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid("Keyguard")) {
                return null;
            }
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("newStringToMatrix parse matrix numbers fail: ", thM10818exceptionOrNullimpl2.getMessage(), ", matrixString=", str, "MatrixUtil-->"));
            return null;
        }
        Matrix matrix4 = (Matrix) objM10817constructorimpl2;
        if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid("Keyguard")) {
            return matrix4;
        }
        StringBuilder sbM4621m = ConstraintSet$$ExternalSyntheticOutline0.m4621m(i, "newStringToMatrix originMatrix=", str, " matrixWidth= ", " matrixHeight = ");
        sbM4621m.append(i2);
        sbM4621m.append(", resultMatrix=");
        sbM4621m.append(matrix4);
        Log.d("SystemUi--Keyguard", "MatrixUtil-->".concat(sbM4621m.toString()));
        return matrix4;
    }
}
