package com.android.systemui.headline.ui.compose;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitionLayoutScope;
import com.android.compose.animation.scene.Swipe;
import com.android.compose.animation.scene.UserActionResult;
import com.android.systemui.headline.ui.viewmodel.HeadlineItem;
import com.android.systemui.headline.ui.viewmodel.HeadlineItemKey;
import com.android.systemui.headline.ui.viewmodel.HeadlineViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.HeadlineItemImpl;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class HeadlineImplKt$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ HeadlineImplKt$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Map mapBuild;
        switch (this.$r8$classId) {
            case 0:
                List list = (List) this.f$0;
                HeadlineViewModel headlineViewModel = (HeadlineViewModel) this.f$1;
                SceneTransitionLayoutScope sceneTransitionLayoutScope = (SceneTransitionLayoutScope) obj;
                SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, HeadlineViewModel.Companion.getGoneScene(), null, ComposableSingletons$HeadlineImplKt.INSTANCE.getLambda$1326686429$vendor__oplus__packages__apps__systemui__pods__headline__ui__android_common__com_android_systemui_headline_ui_main(), 14);
                int i = 0;
                for (Object obj2 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                        throw null;
                    }
                    HeadlineItem headlineItem = (HeadlineItem) obj2;
                    Integer numValueOf = Integer.valueOf(i);
                    if (i <= 0) {
                        numValueOf = null;
                    }
                    HeadlineItem headlineItem2 = numValueOf != null ? (HeadlineItem) list.get(numValueOf.intValue() - 1) : null;
                    Integer numValueOf2 = Integer.valueOf(i);
                    if (i >= CollectionsKt__CollectionsKt.getLastIndex(list)) {
                        numValueOf2 = null;
                    }
                    HeadlineItem headlineItem3 = numValueOf2 != null ? (HeadlineItem) list.get(numValueOf2.intValue() + 1) : null;
                    HeadlineItemImpl headlineItemImpl = (HeadlineItemImpl) headlineItem;
                    SceneKey sceneKeyM5801toSceneKeyimpl = HeadlineItemKey.m5801toSceneKeyimpl(headlineItemImpl.mo5799getKeyZHqxNPE());
                    if (headlineItem2 == null && headlineItem3 == null) {
                        mapBuild = MapsKt__MapsKt.emptyMap();
                    } else {
                        Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
                        if (headlineItem2 != null) {
                        }
                        if (headlineItem3 != null) {
                            mapCreateMapBuilder.put(Swipe.Companion.getStart(), UserActionResult.Companion.invoke$default(UserActionResult.Companion, HeadlineItemKey.m5801toSceneKeyimpl(((HeadlineItemImpl) headlineItem3).mo5799getKeyZHqxNPE()), null, 6));
                        }
                        mapBuild = MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
                    }
                    HeadlineImplKt$$ExternalSyntheticLambda4 headlineImplKt$$ExternalSyntheticLambda4 = new HeadlineImplKt$$ExternalSyntheticLambda4();
                    headlineImplKt$$ExternalSyntheticLambda4.f$0 = headlineItemImpl;
                    headlineImplKt$$ExternalSyntheticLambda4.f$1 = headlineItem2;
                    headlineImplKt$$ExternalSyntheticLambda4.f$2 = headlineItem3;
                    headlineImplKt$$ExternalSyntheticLambda4.f$3 = headlineViewModel;
                    VarHandle.storeStoreFence();
                    SceneTransitionLayoutScope.scene$default(sceneTransitionLayoutScope, sceneKeyM5801toSceneKeyimpl, mapBuild, ComposableLambdaKt.composableLambdaInstance(1416228269, true, headlineImplKt$$ExternalSyntheticLambda4), 12);
                    i = i2;
                }
                return Unit.INSTANCE;
            case 1:
                DrawScope drawScope = (DrawScope) obj;
                DrawScope.m3245drawCircleVaOC9Bg$default(drawScope, Color.Companion.m3018getBlack0d7_KjU(), ((Number) ((Animatable) this.f$0).getValue()).floatValue() * (Size.m2873getMinDimensionimpl(drawScope.mo3230getSizeNHjbRc()) / 2.0f), 0L, ((Number) ((Animatable) this.f$1).getValue()).floatValue(), null, 0, 116);
                return Unit.INSTANCE;
            default:
                Context context = (Context) this.f$0;
                Function0 function0 = (Function0) this.f$1;
                FrameLayout frameLayout = new FrameLayout(context);
                ImageView imageView = (ImageView) function0.invoke();
                if (imageView != null) {
                    ViewParent parent = imageView.getParent();
                    ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                    if (viewGroup != null) {
                        viewGroup.removeView(imageView);
                        viewGroup.removeTransientView(imageView);
                    }
                    frameLayout.addView(imageView);
                }
                return frameLayout;
        }
    }
}
