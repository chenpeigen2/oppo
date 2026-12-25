package com.oplus.systemui.notification.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.TextView;
import com.android.systemui.R;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.dialog.adapter.ChoiceListAdapter;
import com.oplus.systemui.notification.dialog.COUIAnnotationLinkSpan;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SingleChoiceDialogBuilder extends COUIAlertDialogBuilder {
    public static final Companion Companion = new Companion();
    private static final String DEFAULT_STRING_INPUT = "%s";
    private String appName;
    private final Context context;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.notification.dialog.SingleChoiceDialogBuilder$setSingleChoiceItemsWithLink$1, reason: invalid class name */
    public final class AnonymousClass1 implements DialogInterface.OnClickListener {
        public /* synthetic */ Function1 $onItemClick;

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            Function1 function1 = this.$onItemClick;
            if (function1 != null) {
                function1.invoke(Integer.valueOf(i));
            }
        }
    }

    public SingleChoiceDialogBuilder(Context context, int i) {
        super(context, i);
        this.context = context;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final SingleChoiceDialogBuilder setSingleChoiceItemsWithLink(final CharSequence[] charSequenceArr, CharSequence[] charSequenceArr2, Function1 function1, Function0 function0) {
        ArrayList arrayList = new ArrayList(charSequenceArr2.length);
        for (CharSequence charSequence : charSequenceArr2) {
            SingleChoiceDialogBuilder$showNotificationLink$1$linkInfo$1 singleChoiceDialogBuilder$showNotificationLink$1$linkInfo$1 = new SingleChoiceDialogBuilder$showNotificationLink$1$linkInfo$1();
            singleChoiceDialogBuilder$showNotificationLink$1$linkInfo$1.$onLinkClick = function0;
            VarHandle.storeStoreFence();
            Pair<SpannableStringBuilder, Boolean> pairLinkify = COUIAnnotationLinkSpan.Companion.linkify(this.context, charSequence, new COUIAnnotationLinkSpan.LinkInfo(COUIAnnotationLinkSpan.LinkInfo.DEFAULT_ANNOTATION, singleChoiceDialogBuilder$showNotificationLink$1$linkInfo$1));
            SpannableStringBuilder first = pairLinkify.getFirst();
            String str = this.appName;
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) first, DEFAULT_STRING_INPUT, 0, false, 6);
            if (iIndexOf$default != -1) {
                if (str == null) {
                    str = "";
                }
                first.replace(iIndexOf$default, iIndexOf$default + 2, (CharSequence) new SpannableString(str));
            }
            arrayList.add(TuplesKt.to(first, pairLinkify.getSecond()));
        }
        final Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        final Context context = this.context;
        ArrayList arrayList2 = new ArrayList(pairArr.length);
        for (Pair pair : pairArr) {
            arrayList2.add((CharSequence) pair.getFirst());
        }
        final CharSequence[] charSequenceArr3 = (CharSequence[]) arrayList2.toArray(new CharSequence[0]);
        final boolean[] zArr = {true, false};
        ListAdapter listAdapter = new ChoiceListAdapter(charSequenceArr, context, charSequenceArr3, zArr) { // from class: com.oplus.systemui.notification.dialog.SingleChoiceDialogBuilder$createChoiceAdapter$1
            @Override // com.coui.appcompat.dialog.adapter.ChoiceListAdapter, android.widget.Adapter
            public final View getView(int i, View view, ViewGroup viewGroup) throws Resources.NotFoundException {
                View view2 = super.getView(i, view, viewGroup);
                TextView textView = (TextView) view2.findViewById(R.id.summary_text2);
                if (textView != null) {
                    textView.setMovementMethod(((Boolean) pairArr[i].getSecond()).booleanValue() ? LinkMovementMethod.getInstance() : null);
                    textView.setImportantForAccessibility(0);
                    SingleChoiceDialogBuilder$createChoiceAdapter$1$getView$1$1 singleChoiceDialogBuilder$createChoiceAdapter$1$getView$1$1 = new SingleChoiceDialogBuilder$createChoiceAdapter$1$getView$1$1();
                    singleChoiceDialogBuilder$createChoiceAdapter$1$getView$1$1.$parent = viewGroup;
                    singleChoiceDialogBuilder$createChoiceAdapter$1$getView$1$1.$view = view2;
                    singleChoiceDialogBuilder$createChoiceAdapter$1$getView$1$1.$position = i;
                    VarHandle.storeStoreFence();
                    textView.setOnClickListener(singleChoiceDialogBuilder$createChoiceAdapter$1$getView$1$1);
                }
                return view2;
            }
        };
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$onItemClick = function1;
        VarHandle.storeStoreFence();
        m8903setSingleChoiceItems(listAdapter, 0, (DialogInterface.OnClickListener) anonymousClass1);
        return this;
    }
}
