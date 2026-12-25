package com.android.systemui.touch;

import android.graphics.Rect;
import android.graphics.Region;
import android.view.AttachedSurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class TouchInsetManager$$ExternalSyntheticLambda1 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HashMap f$0;

    public /* synthetic */ TouchInsetManager$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.$r8$classId;
        HashMap map = this.f$0;
        switch (i) {
            case 0:
                Stream stream = ((HashMap) obj).entrySet().stream();
                TouchInsetManager$$ExternalSyntheticLambda1 touchInsetManager$$ExternalSyntheticLambda1 = new TouchInsetManager$$ExternalSyntheticLambda1(2);
                touchInsetManager$$ExternalSyntheticLambda1.f$0 = map;
                VarHandle.storeStoreFence();
                stream.forEach(touchInsetManager$$ExternalSyntheticLambda1);
                break;
            case 1:
                Map.Entry entry = (Map.Entry) obj;
                AttachedSurfaceControl attachedSurfaceControl = (AttachedSurfaceControl) entry.getKey();
                if (!map.containsKey(attachedSurfaceControl)) {
                    attachedSurfaceControl.setTouchableRegion(null);
                }
                ((Region) entry.getValue()).recycle();
                break;
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                AttachedSurfaceControl attachedSurfaceControl2 = (AttachedSurfaceControl) entry2.getKey();
                if (!map.containsKey(attachedSurfaceControl2)) {
                    map.put(attachedSurfaceControl2, Region.obtain());
                }
                ((Region) map.get(attachedSurfaceControl2)).op((Region) entry2.getValue(), Region.Op.UNION);
                break;
            default:
                View view = (View) obj;
                AttachedSurfaceControl rootSurfaceControl = view.getRootSurfaceControl();
                if (rootSurfaceControl != null) {
                    if (!map.containsKey(rootSurfaceControl)) {
                        map.put(rootSurfaceControl, Region.obtain());
                    }
                    Rect rect = new Rect();
                    view.getDrawingRect(rect);
                    ((ViewGroup) view.getRootView()).offsetDescendantRectToMyCoords(view, rect);
                    ((Region) map.get(rootSurfaceControl)).op(rect, Region.Op.UNION);
                    break;
                }
                break;
        }
    }
}
