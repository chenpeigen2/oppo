package com.oplus.systemui.statusbar.seeding.anim;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface IStatusBarViewProvider {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.seeding.anim.IStatusBarViewProvider$endAreaIcons$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1, StatusBarViewProviderKt.class, "iconRecognizer", "iconRecognizer(Landroid/view/View;)Z", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(StatusBarViewProviderKt.access$iconRecognizer((View) obj));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.seeding.anim.IStatusBarViewProvider$startAreaIcons$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final /* synthetic */ class C22891 extends FunctionReferenceImpl implements Function1 {
        public static final C22891 INSTANCE = new C22891();

        public C22891() {
            super(1, StatusBarViewProviderKt.class, "iconRecognizer", "iconRecognizer(Landroid/view/View;)Z", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return Boolean.valueOf(StatusBarViewProviderKt.access$iconRecognizer((View) obj));
        }
    }

    default List<View> endAreaIcons() {
        ViewGroup endAreaContent = getEndAreaContent();
        AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE;
        ArrayList arrayList = new ArrayList();
        StatusBarViewProviderKt.dfsTraverse(endAreaContent, anonymousClass1, arrayList);
        return arrayList;
    }

    ViewGroup getEndAreaContent();

    ViewGroup getStartAreaContent();

    ViewGroup getStatusBarContent();

    default List<View> startAreaIcons() {
        ViewGroup startAreaContent = getStartAreaContent();
        C22891 c22891 = C22891.INSTANCE;
        ArrayList arrayList = new ArrayList();
        StatusBarViewProviderKt.dfsTraverse(startAreaContent, c22891, arrayList);
        return arrayList;
    }
}
