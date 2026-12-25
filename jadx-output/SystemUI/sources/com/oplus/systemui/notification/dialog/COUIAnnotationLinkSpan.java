package com.oplus.systemui.notification.dialog;

import android.content.Context;
import android.text.Annotation;
import android.text.SpannableStringBuilder;
import com.coui.appcompat.clickablespan.COUIClickableSpan;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class COUIAnnotationLinkSpan extends COUIClickableSpan {
    public static final Companion Companion = new Companion();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Pair<SpannableStringBuilder, Boolean> linkify(Context context, CharSequence charSequence, LinkInfo... linkInfoArr) {
            LinkInfo linkInfo;
            COUIClickableSpan.SpannableStrClickListener listener;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append(charSequence);
            Annotation[] annotationArr = (Annotation[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), Annotation.class);
            annotationArr.getClass();
            for (Annotation annotation : annotationArr) {
                String value = annotation.getValue();
                int length = linkInfoArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        linkInfo = null;
                        break;
                    }
                    linkInfo = linkInfoArr[i];
                    if (Intrinsics.areEqual(linkInfo.getAnnotation(), value)) {
                        break;
                    }
                    i++;
                }
                if (linkInfo != null && (listener = linkInfo.getListener()) != null) {
                    int spanStart = spannableStringBuilder.getSpanStart(annotation);
                    int spanEnd = spannableStringBuilder.getSpanEnd(annotation);
                    COUIAnnotationLinkSpan cOUIAnnotationLinkSpan = new COUIAnnotationLinkSpan(context);
                    cOUIAnnotationLinkSpan.setStatusBarClickListener(listener);
                    spannableStringBuilder.setSpan(cOUIAnnotationLinkSpan, spanStart, spanEnd, 33);
                }
            }
            return new Pair<>(spannableStringBuilder, Boolean.valueOf(!(annotationArr.length == 0)));
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LinkInfo {
        public static final Companion Companion = new Companion();
        public static final String DEFAULT_ANNOTATION = "link";
        private final String annotation;
        private final COUIClickableSpan.SpannableStrClickListener listener;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
        }

        public LinkInfo(String str, COUIClickableSpan.SpannableStrClickListener spannableStrClickListener) {
            this.annotation = str;
            this.listener = spannableStrClickListener;
        }

        public final String component1() {
            return this.annotation;
        }

        public final COUIClickableSpan.SpannableStrClickListener component2() {
            return this.listener;
        }

        public final LinkInfo copy(String str, COUIClickableSpan.SpannableStrClickListener spannableStrClickListener) {
            return new LinkInfo(str, spannableStrClickListener);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LinkInfo)) {
                return false;
            }
            LinkInfo linkInfo = (LinkInfo) obj;
            return Intrinsics.areEqual(this.annotation, linkInfo.annotation) && Intrinsics.areEqual(this.listener, linkInfo.listener);
        }

        public final String getAnnotation() {
            return this.annotation;
        }

        public final COUIClickableSpan.SpannableStrClickListener getListener() {
            return this.listener;
        }

        public final int hashCode() {
            int iHashCode = this.annotation.hashCode() * 31;
            COUIClickableSpan.SpannableStrClickListener spannableStrClickListener = this.listener;
            return iHashCode + (spannableStrClickListener == null ? 0 : spannableStrClickListener.hashCode());
        }

        public String toString() {
            return "LinkInfo(annotation=" + this.annotation + ", listener=" + this.listener + ")";
        }
    }

    public COUIAnnotationLinkSpan(Context context) {
        super(context);
    }
}
