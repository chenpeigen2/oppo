package com.android.systemui.volume.panel.ui.layout;

import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.systemui.volume.panel.ui.viewmodel.ComponentState;
import com.android.systemui.volume.panel.ui.viewmodel.ComponentStateKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class ComponentsLayoutKt {
    public static final String toLogString(ComponentsLayout componentsLayout) {
        final int i = 0;
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(componentsLayout.getHeaderComponents(), null, null, null, new Function1() { // from class: com.android.systemui.volume.panel.ui.layout.ComponentsLayoutKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ComponentState componentState = (ComponentState) obj;
                switch (i) {
                }
                return ComponentStateKt.toLogString(componentState);
            }
        }, 31);
        final int i2 = 1;
        String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(componentsLayout.getContentComponents(), null, null, null, new Function1() { // from class: com.android.systemui.volume.panel.ui.layout.ComponentsLayoutKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ComponentState componentState = (ComponentState) obj;
                switch (i2) {
                }
                return ComponentStateKt.toLogString(componentState);
            }
        }, 31);
        final int i3 = 2;
        return FontRequest$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("( headerComponents=", strJoinToString$default, " contentComponents=", strJoinToString$default2, " footerComponents="), CollectionsKt___CollectionsKt.joinToString$default(componentsLayout.getFooterComponents(), null, null, null, new Function1() { // from class: com.android.systemui.volume.panel.ui.layout.ComponentsLayoutKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                ComponentState componentState = (ComponentState) obj;
                switch (i3) {
                }
                return ComponentStateKt.toLogString(componentState);
            }
        }, 31), " bottomBarComponent=", ComponentStateKt.toLogString(componentsLayout.getBottomBarComponent()), " )");
    }
}
