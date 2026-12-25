package com.oplus.systemui.common.util;

import android.animation.Animator;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowManagerGlobal;
import android.view.animation.Animation;
import androidx.activity.result.ActivityResultRegistry$$ExternalSyntheticOutline0;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.qs.deprecated.QSPanel;
import com.oplusos.systemui.common.util.memory.BaseUtil;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.TreeSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ViewUtil extends BaseUtil {
    public static String drawableToString(String str, Drawable drawable) {
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, "[Drawable : ");
        sbM16m.append(drawable.getClass().getCanonicalName());
        sbM16m.append(" width= ");
        sbM16m.append(drawable.getIntrinsicWidth());
        sbM16m.append(" height= ");
        sbM16m.append(drawable.getIntrinsicHeight());
        sbM16m.append(" alpha= ");
        sbM16m.append(drawable.getAlpha());
        sbM16m.append("]");
        return sbM16m.toString();
    }

    public static void dumpCoreViewObjects(PrintWriter printWriter) throws Resources.NotFoundException {
        String string;
        String resourceName;
        String string2;
        ArrayList windowViews = WindowManagerGlobal.getInstance().getWindowViews();
        HashMap map = new HashMap();
        int size = windowViews.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = windowViews.get(i2);
            i2++;
            View view = (View) obj;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null && (layoutParams instanceof WindowManager.LayoutParams)) {
                map.put(((WindowManager.LayoutParams) layoutParams).getTitle().toString(), view);
            }
        }
        StringBuilder sbM = OplusLockIconView$$ExternalSyntheticOutline0.m("", "Amount of Window views : ", printWriter);
        sbM.append(windowViews.size());
        printWriter.println(sbM.toString());
        Iterator it = new TreeSet(map.keySet()).iterator();
        while (it.hasNext()) {
            WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) ((View) map.get((String) it.next())).getLayoutParams();
            printWriter.println("Dump Window : " + ((Object) layoutParams2.getTitle()));
            printWriter.println(layoutParams2.toString());
            printWriter.println("-------------------------------------------------------------------------------------");
        }
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        StringBuilder sb = new StringBuilder("QSPanel Leak Object :");
        ArrayList arrayList = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList.get(i5);
            i5++;
            View view2 = (View) obj2;
            String canonicalName = view2.getClass().getCanonicalName();
            BaseUtil.increaseCountsInMap(map2, canonicalName);
            if (view2.isAttachedToWindow()) {
                i3++;
            } else {
                i4++;
                BaseUtil.increaseCountsInMap(map3, canonicalName);
                if (view2 instanceof QSPanel) {
                    sb.append(" [" + view2.hashCode() + "/" + Integer.toHexString(view2.hashCode()) + "]");
                }
            }
        }
        printWriter.println("\nView amount : " + (i3 + i4));
        printWriter.println("View amount which has been attached to window : " + i3);
        printWriter.println("View amount which does not attached to window : " + i4);
        Iterator it2 = new TreeSet(map2.keySet()).iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            StringBuilder sbM2 = ActivityResultRegistry$$ExternalSyntheticOutline0.m("\t", str, " amount=");
            sbM2.append(map2.get(str));
            printWriter.println(sbM2.toString());
        }
        printWriter.println("");
        Iterator it3 = new TreeSet(map3.keySet()).iterator();
        while (it3.hasNext()) {
            String str2 = (String) it3.next();
            StringBuilder sbM3 = ActivityResultRegistry$$ExternalSyntheticOutline0.m("\tNot attached to window : ", str2, " amount=");
            sbM3.append(map2.get(str2));
            printWriter.println(sbM3.toString());
        }
        printWriter.println("");
        printWriter.println("QSPanel not attach to window : ".concat(sb.toString()));
        ArrayList arrayList2 = new ArrayList();
        HashMap map4 = new HashMap();
        int size3 = arrayList2.size();
        int i6 = 0;
        int i7 = 0;
        while (i7 < size3) {
            Object obj3 = arrayList2.get(i7);
            i7++;
            BitmapDrawable bitmapDrawable = (BitmapDrawable) obj3;
            i++;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (bitmap != null) {
                int allocationByteCount = bitmap.getAllocationByteCount();
                i6 += allocationByteCount;
                if (allocationByteCount >= 100000) {
                    Drawable.Callback callback = bitmapDrawable.getCallback();
                    if (callback == null) {
                        string = "NoCallback";
                    } else if (callback instanceof View) {
                        View view3 = (View) callback;
                        try {
                            resourceName = view3.getResources().getResourceName(view3.getId());
                        } catch (Exception unused) {
                            resourceName = "Unknown";
                        }
                        try {
                            string2 = view3.getViewRootImpl().getTitle().toString();
                        } catch (Exception unused2) {
                            string2 = "NoAttach";
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(view3.getClass().getCanonicalName());
                        sb2.append("_");
                        sb2.append(view3.hashCode());
                        sb2.append("[");
                        sb2.append(resourceName);
                        string = Fragment$5$$ExternalSyntheticOutline0.m(" in Window:", string2, "]", sb2);
                    } else {
                        string = callback.toString();
                    }
                    StringBuilder sb3 = (StringBuilder) map4.get(string);
                    if (sb3 == null) {
                        sb3 = new StringBuilder();
                        map4.put(string, sb3);
                    }
                    sb3.append(drawableToString("", bitmapDrawable));
                }
            }
        }
        printWriter.println("");
        printWriter.println("BitmapDrawable amount=" + i + ", totalAllocSize=" + (i6 / 1000) + "KB");
        printWriter.println("Larged bitmap holds by BitmapDrawable:");
        Iterator it4 = new TreeSet(map4.keySet()).iterator();
        while (it4.hasNext()) {
            String str3 = (String) it4.next();
            StringBuilder sbM4 = ActivityResultRegistry$$ExternalSyntheticOutline0.m("\t", str3, " holds ");
            sbM4.append(((StringBuilder) map4.get(str3)).toString());
            printWriter.println(sbM4.toString());
        }
        BaseUtil.dumpClassObjectSimply(printWriter, Drawable.class);
        BaseUtil.dumpClassObjectSimply(printWriter, Bitmap.class);
        BaseUtil.dumpClassObjectSimply(printWriter, Animator.class);
        BaseUtil.dumpClassObjectSimply(printWriter, Animation.class);
    }

    public final void dumpViewHierarchy(String str, PrintWriter printWriter, View view, ArrayList arrayList) throws Resources.NotFoundException {
        String strM;
        printWriter.print(str);
        if (view == null) {
            printWriter.println("null");
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(view.getClass().getName());
        sb.append("_");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("{");
        int id = view.getId();
        if (id > 0 && Resources.resourceHasPackage(id)) {
            Resources resources = view.getResources();
            String resourcePackageName = resources.getResourcePackageName(id);
            String resourceTypeName = resources.getResourceTypeName(id);
            String resourceEntryName = resources.getResourceEntryName(id);
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("pkgname=", resourcePackageName, " typename=", resourceTypeName, " entryname=");
            sbM.append(resourceEntryName);
            sbM.append("  /  ");
            sb.append(sbM.toString());
        }
        int visibility = view.getVisibility();
        if (visibility == 0) {
            sb.append("VISIBLE");
        } else if (visibility == 4) {
            sb.append("INVISIBLE");
        } else if (visibility != 8) {
            sb.append("UNKNOW-VISIBILITY");
        } else {
            sb.append("GONE");
        }
        sb.append(view.isFocusable() ? " Focusable" : " UnFocusable");
        sb.append(view.isClickable() ? " Clickable" : " UnClickable");
        sb.append(view.isLongClickable() ? " LongClickable" : " UnLongClickable");
        sb.append(" alpha= " + view.getAlpha() + " width= " + view.getWidth() + " height= " + view.getHeight());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        StringBuilder sb2 = new StringBuilder(" visibleAreaOnScreen=");
        int i = 0;
        int i2 = iArr[0];
        sb2.append(new Rect(i2, iArr[1], view.getWidth() + i2, view.getHeight() + iArr[1]));
        sb.append(sb2.toString());
        sb.append("}");
        printWriter.println(sb.toString());
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            if (childCount <= 0) {
                return;
            }
            String strConcat = str.concat("  ");
            while (i < childCount) {
                dumpViewHierarchy(strConcat, printWriter, viewGroup.getChildAt(i), arrayList);
                i++;
            }
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Drawable drawable = (Drawable) obj;
            if (drawable.getCallback() == view) {
                printWriter.println(drawableToString(str, drawable));
                if (drawable instanceof BitmapDrawable) {
                    Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                    if (bitmap == null || bitmap.isRecycled()) {
                        strM = "";
                    } else {
                        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, "[Bitmap : width=");
                        sbM16m.append(bitmap.getWidth());
                        sbM16m.append(" height=");
                        sbM16m.append(bitmap.getHeight());
                        sbM16m.append(" format=");
                        sbM16m.append(bitmap.getConfig());
                        sbM16m.append(" size=");
                        strM = SurfaceContainer$$ExternalSyntheticOutline0.m(bitmap.getAllocationByteCount() / 1000, "KB]", sbM16m);
                    }
                    printWriter.println(strM);
                }
            }
        }
    }
}
