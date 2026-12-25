package com.android.systemui.accessibility.floatingmenu;

import android.text.Annotation;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import com.android.systemui.accessibility.floatingmenu.AnnotationLinkSpan;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Stream;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class AnnotationLinkSpan$$ExternalSyntheticLambda0 implements Consumer {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ SpannableStringBuilder f$1;
    public /* synthetic */ SpannableString f$2;

    public /* synthetic */ AnnotationLinkSpan$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                AnnotationLinkSpan.LinkInfo[] linkInfoArr = (AnnotationLinkSpan.LinkInfo[]) this.f$0;
                SpannableStringBuilder spannableStringBuilder = this.f$1;
                SpannableString spannableString = this.f$2;
                Annotation annotation = (Annotation) obj;
                String value = annotation.getValue();
                Stream stream = Arrays.asList(linkInfoArr).stream();
                AnnotationLinkSpan$$ExternalSyntheticLambda1 annotationLinkSpan$$ExternalSyntheticLambda1 = new AnnotationLinkSpan$$ExternalSyntheticLambda1();
                annotationLinkSpan$$ExternalSyntheticLambda1.f$0 = value;
                VarHandle.storeStoreFence();
                Optional optionalFlatMap = stream.filter(annotationLinkSpan$$ExternalSyntheticLambda1).findFirst().flatMap(new AnnotationLinkSpan$$ExternalSyntheticLambda2());
                AnnotationLinkSpan$$ExternalSyntheticLambda0 annotationLinkSpan$$ExternalSyntheticLambda0 = new AnnotationLinkSpan$$ExternalSyntheticLambda0(1);
                annotationLinkSpan$$ExternalSyntheticLambda0.f$1 = spannableStringBuilder;
                annotationLinkSpan$$ExternalSyntheticLambda0.f$2 = spannableString;
                annotationLinkSpan$$ExternalSyntheticLambda0.f$0 = annotation;
                VarHandle.storeStoreFence();
                optionalFlatMap.ifPresent(annotationLinkSpan$$ExternalSyntheticLambda0);
                break;
            default:
                SpannableStringBuilder spannableStringBuilder2 = this.f$1;
                SpannableString spannableString2 = this.f$2;
                Annotation annotation2 = (Annotation) this.f$0;
                AnnotationLinkSpan annotationLinkSpan = new AnnotationLinkSpan();
                annotationLinkSpan.mClickListener = Optional.ofNullable((View.OnClickListener) obj);
                VarHandle.storeStoreFence();
                spannableStringBuilder2.setSpan(annotationLinkSpan, spannableString2.getSpanStart(annotation2), spannableString2.getSpanEnd(annotation2), spannableString2.getSpanFlags(annotationLinkSpan));
                break;
        }
    }
}
