package androidx.activity;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class EdgeToEdge {
    private static EdgeToEdgeImpl Impl;
    public static final int DefaultLightScrim = Color.argb(230, 255, 255, 255);
    public static final int DefaultDarkScrim = Color.argb(128, 27, 27, 27);

    public static final void enable(ComponentActivity componentActivity, SystemBarStyle systemBarStyle, SystemBarStyle systemBarStyle2) {
        View decorView = componentActivity.getWindow().getDecorView();
        EdgeToEdgeImpl edgeToEdgeApi35 = Impl;
        if (edgeToEdgeApi35 == null) {
            edgeToEdgeApi35 = new EdgeToEdgeApi35();
            Impl = edgeToEdgeApi35;
        }
        final EdgeToEdge$$ExternalSyntheticLambda0 edgeToEdge$$ExternalSyntheticLambda0 = new EdgeToEdge$$ExternalSyntheticLambda0();
        edgeToEdge$$ExternalSyntheticLambda0.f$0 = edgeToEdgeApi35;
        edgeToEdge$$ExternalSyntheticLambda0.f$1 = systemBarStyle;
        edgeToEdge$$ExternalSyntheticLambda0.f$2 = systemBarStyle2;
        edgeToEdge$$ExternalSyntheticLambda0.f$3 = componentActivity;
        edgeToEdge$$ExternalSyntheticLambda0.f$4 = decorView;
        VarHandle.storeStoreFence();
        ViewGroup viewGroup = (ViewGroup) decorView;
        Iterator<Object> it = ViewGroupKt.getChildren(viewGroup).iterator();
        while (true) {
            if (!it.hasNext()) {
                final Context context = viewGroup.getContext();
                View view = new View(context) { // from class: androidx.activity.EdgeToEdge$enableEdgeToEdge$1$2
                    @Override // android.view.View
                    public final void onConfigurationChanged(Configuration configuration) {
                        edgeToEdge$$ExternalSyntheticLambda0.run();
                    }
                };
                view.setTag(edgeToEdgeApi35);
                view.setVisibility(8);
                view.setWillNotDraw(true);
                viewGroup.addView(view);
                break;
            }
            if (((View) it.next()).getTag() instanceof EdgeToEdgeImpl) {
                break;
            }
        }
        edgeToEdge$$ExternalSyntheticLambda0.run();
        ((EdgeToEdgeApi30) edgeToEdgeApi35).adjustLayoutInDisplayCutoutMode(componentActivity.getWindow());
    }

    public static /* synthetic */ void enable$default(ComponentActivity componentActivity, SystemBarStyle systemBarStyle, int i) {
        if ((i & 1) != 0) {
            systemBarStyle = SystemBarStyle.Companion.auto(0, 0, new SystemBarStyle$Companion$$ExternalSyntheticLambda0(2));
        }
        enable(componentActivity, systemBarStyle, SystemBarStyle.Companion.auto(DefaultLightScrim, DefaultDarkScrim, new SystemBarStyle$Companion$$ExternalSyntheticLambda0(2)));
    }

    public static final int getDefaultDarkScrim() {
        return DefaultDarkScrim;
    }

    public static /* synthetic */ void getDefaultDarkScrim$annotations() {
    }

    public static final int getDefaultLightScrim() {
        return DefaultLightScrim;
    }

    public static /* synthetic */ void getDefaultLightScrim$annotations() {
    }

    public static final void enable(ComponentActivity componentActivity, SystemBarStyle systemBarStyle) {
        enable$default(componentActivity, systemBarStyle, 2);
    }

    public static final void enable(ComponentActivity componentActivity) {
        enable$default(componentActivity, null, 3);
    }
}
