package androidx.recyclerview.widget;

import android.util.Log;
import android.view.View;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class ChildHelper$$ExternalSyntheticOutline0 {
    public static void m(int i, String str, String str2, String str3) {
        Log.w(str3, str + i + str2);
    }

    public static String m(View view, String str) {
        return str + view;
    }

    public static String m(RecyclerView recyclerView, StringBuilder sb) {
        sb.append(recyclerView.exceptionLabel());
        return sb.toString();
    }

    public static void m(float f, int i, String str, String str2, StringBuilder sb) {
        sb.append(f);
        sb.append(str);
        sb.append(i);
        sb.append(str2);
    }

    public static void m(float f, String str, StringBuilder sb) {
        sb.append(f);
        Log.d(str, sb.toString());
    }

    public static COUISpringForce m(float f, float f2) {
        COUISpringForce cOUISpringForce = new COUISpringForce();
        cOUISpringForce.setBounce(f);
        cOUISpringForce.setResponse(f2);
        return cOUISpringForce;
    }

    public static void m(String str, StringBuilder sb, boolean z) {
        sb.append(z);
        Log.d(str, sb.toString());
    }
}
