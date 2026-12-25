package com.oplus.systemui.subdisplay.security;

import android.content.Context;
import android.util.Log;
import com.oplus.systemui.subdisplay.security.SubCOUILockPatternView;
import java.io.UnsupportedEncodingException;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class SubCOUILockPatternUtils {
    public SubCOUILockPatternUtils(Context context) {
    }

    public static String patternToString(List list) {
        if (list == null) {
            return "";
        }
        int size = list.size();
        byte[] bArr = new byte[size];
        for (int i = 0; i < size; i++) {
            SubCOUILockPatternView.Cell cell = (SubCOUILockPatternView.Cell) list.get(i);
            bArr[i] = (byte) (cell.getColumn() + (cell.getRow() * 3) + 49);
        }
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            Log.e("COUILockPatternUtils", "patternToString e:" + e.getMessage());
            return null;
        }
    }
}
