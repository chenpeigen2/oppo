package androidx.compose.runtime.tooling;

import com.oplus.flexibletask.utils.FlexibleUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ComposeStackTraceKt {
    private static final String RuntimePackageHash = "9igjgp";

    public static final void appendGroupKeyStackTrace(StringBuilder sb, ComposeStackTrace composeStackTrace) {
        List<ComposeStackTraceFrame> listFilterInternalFramesByGroupKey = filterInternalFramesByGroupKey(composeStackTrace);
        int size = listFilterInternalFramesByGroupKey.size();
        for (int i = 0; i < size; i++) {
            ComposeStackTraceFrame composeStackTraceFrame = listFilterInternalFramesByGroupKey.get(i);
            sb.append("\tat $$compose.m$");
            sb.append(composeStackTraceFrame.getGroupKey());
            sb.append("(SourceFile:1)");
            sb.append('\n');
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003b A[PHI: r10
  0x003b: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v7 java.lang.String) binds: [B:7:0x002c, B:11:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void appendSourceInformationStackTrace(java.lang.StringBuilder r13, androidx.compose.runtime.tooling.ComposeStackTrace r14) {
        /*
            java.util.List r0 = kotlin.collections.CollectionsKt__CollectionsJVMKt.createListBuilder()
            java.util.List r14 = r14.getFrames()
            java.util.List r14 = kotlin.collections.CollectionsKt__ReversedViewsKt.asReversed(r14)
            r1 = r14
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r2 = 0
            r3 = 0
            r5 = r2
            r6 = r5
            r4 = r3
        L18:
            if (r4 >= r1) goto Lc2
            java.lang.Object r7 = r14.get(r4)
            androidx.compose.runtime.tooling.ComposeStackTraceFrame r7 = (androidx.compose.runtime.tooling.ComposeStackTraceFrame) r7
            androidx.compose.runtime.tooling.SourceInformation r8 = r7.getSourceInfo()
            if (r8 == 0) goto Lbe
            boolean r9 = r8.isCall
            java.lang.String r10 = r8.getFunctionName()
            if (r10 != 0) goto L3b
            if (r9 == 0) goto L33
            java.lang.String r10 = "<lambda>"
            goto L34
        L33:
            r10 = r2
        L34:
            if (r10 != 0) goto L3b
            if (r5 != 0) goto L3c
            java.lang.String r5 = "<unknown function>"
            goto L3c
        L3b:
            r5 = r10
        L3c:
            java.lang.String r10 = r8.getSourceFile()
            if (r10 != 0) goto L47
            if (r6 != 0) goto L48
            java.lang.String r6 = "<unknown file>"
            goto L48
        L47:
            r6 = r10
        L48:
            java.util.List r10 = r8.getLocations()
            java.lang.Integer r11 = r7.getGroupOffset()
            if (r11 == 0) goto L77
            java.lang.Integer r11 = r7.getGroupOffset()
            int r11 = r11.intValue()
            int r12 = r10.size()
            if (r11 >= r12) goto L77
            java.lang.Integer r7 = r7.getGroupOffset()
            int r7 = r7.intValue()
            java.lang.Object r7 = r10.get(r7)
            androidx.compose.runtime.tooling.LocationSourceInformation r7 = (androidx.compose.runtime.tooling.LocationSourceInformation) r7
            int r7 = r7.getLineNumber()
            java.lang.String r7 = java.lang.String.valueOf(r7)
            goto L79
        L77:
            java.lang.String r7 = "<unknown line>"
        L79:
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r10.append(r5)
            r11 = 40
            r10.append(r11)
            r10.append(r6)
            r11 = 58
            r10.append(r11)
            r10.append(r7)
            r7 = 41
            r10.append(r7)
            java.lang.String r7 = r10.toString()
            if (r9 != 0) goto La2
            java.lang.Object r9 = kotlin.collections.CollectionsKt__MutableCollectionsKt.removeLastOrNull(r0)
            java.lang.String r9 = (java.lang.String) r9
        La2:
            java.lang.String r9 = r8.getFunctionName()
            java.lang.String r10 = "rememberCompositionContext"
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r10)
            if (r9 == 0) goto Lbb
            java.lang.String r8 = r8.getPackageHash()
            java.lang.String r9 = "9igjgp"
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r9)
            if (r8 == 0) goto Lbb
            goto Lbe
        Lbb:
            r0.add(r7)
        Lbe:
            int r4 = r4 + 1
            goto L18
        Lc2:
            java.util.List r14 = kotlin.collections.CollectionsKt__CollectionsJVMKt.build(r0)
            java.util.List r14 = kotlin.collections.CollectionsKt__ReversedViewsKt.asReversed(r14)
            r0 = r14
            java.util.Collection r0 = (java.util.Collection) r0
            int r0 = r0.size()
        Ld1:
            if (r3 >= r0) goto Le9
            java.lang.Object r1 = r14.get(r3)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r2 = "\tat "
            r13.append(r2)
            r13.append(r1)
            r1 = 10
            r13.append(r1)
            int r3 = r3 + 1
            goto Ld1
        Le9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.tooling.ComposeStackTraceKt.appendSourceInformationStackTrace(java.lang.StringBuilder, androidx.compose.runtime.tooling.ComposeStackTrace):void");
    }

    public static final void appendStackTrace(StringBuilder sb, ComposeStackTrace composeStackTrace) {
        if (composeStackTrace.getHasSourceInformation()) {
            appendSourceInformationStackTrace(sb, composeStackTrace);
        } else {
            appendGroupKeyStackTrace(sb, composeStackTrace);
        }
    }

    public static final Throwable attachComposeStackTrace(Throwable th, Function0 function0) {
        tryAttachComposeStackTrace(th, function0);
        return th;
    }

    public static final List<ComposeStackTraceFrame> filterInternalFramesByGroupKey(ComposeStackTrace composeStackTrace) {
        int[] iArr = {201, 202, 204, FlexibleUtils.ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_BIG_LEFT, FlexibleUtils.ZOOM_TO_CANVAS_STATE_TWO_APP_MINIMIZED_BIG_RIGHT, 125, -127, 126665345, 200};
        int size = composeStackTrace.getFrames().size();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            ComposeStackTraceFrame composeStackTraceFrame = composeStackTrace.getFrames().get(i);
            if (!ArraysKt___ArraysKt.contains(iArr, composeStackTraceFrame.getGroupKey())) {
                if (composeStackTraceFrame.getGroupKey() == 100) {
                    int i3 = i + 2;
                    if (i3 < size && composeStackTrace.getFrames().get(i3).getGroupKey() == 1000) {
                        break;
                    }
                    CollectionsKt__MutableCollectionsKt.removeLastOrNull(arrayList);
                } else {
                    arrayList.add(composeStackTraceFrame);
                }
            }
            i = i2;
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean tryAttachComposeStackTrace(java.lang.Throwable r5, kotlin.jvm.functions.Function0 r6) {
        /*
            java.util.List r0 = kotlin.ExceptionsKt__ExceptionsKt.getSuppressedExceptions(r5)
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1
            int r1 = r1.size()
            r2 = 0
            r3 = r2
        Ld:
            if (r3 >= r1) goto L1d
            java.lang.Object r4 = r0.get(r3)
            java.lang.Throwable r4 = (java.lang.Throwable) r4
            boolean r4 = r4 instanceof androidx.compose.runtime.tooling.DiagnosticComposeException
            if (r4 == 0) goto L1a
            return r2
        L1a:
            int r3 = r3 + 1
            goto Ld
        L1d:
            java.lang.Object r6 = r6.invoke()     // Catch: java.lang.Throwable -> L49
            androidx.compose.runtime.tooling.ComposeStackTrace r6 = (androidx.compose.runtime.tooling.ComposeStackTrace) r6     // Catch: java.lang.Throwable -> L49
            if (r6 == 0) goto L58
            boolean r0 = r6.getHasSourceInformation()     // Catch: java.lang.Throwable -> L49
            if (r0 == 0) goto L4b
            java.util.List r0 = r6.getFrames()     // Catch: java.lang.Throwable -> L49
            r1 = r0
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L49
            int r1 = r1.size()     // Catch: java.lang.Throwable -> L49
            r3 = r2
        L37:
            if (r3 >= r1) goto L58
            java.lang.Object r4 = r0.get(r3)     // Catch: java.lang.Throwable -> L49
            androidx.compose.runtime.tooling.ComposeStackTraceFrame r4 = (androidx.compose.runtime.tooling.ComposeStackTraceFrame) r4     // Catch: java.lang.Throwable -> L49
            androidx.compose.runtime.tooling.SourceInformation r4 = r4.getSourceInfo()     // Catch: java.lang.Throwable -> L49
            if (r4 == 0) goto L46
            goto L57
        L46:
            int r3 = r3 + 1
            goto L37
        L49:
            r6 = move-exception
            goto L65
        L4b:
            java.util.List r0 = r6.getFrames()     // Catch: java.lang.Throwable -> L49
            java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Throwable -> L49
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L49
            if (r0 != 0) goto L58
        L57:
            r2 = 1
        L58:
            if (r2 == 0) goto L63
            androidx.compose.runtime.tooling.DiagnosticComposeException r0 = new androidx.compose.runtime.tooling.DiagnosticComposeException     // Catch: java.lang.Throwable -> L49
            r6.getClass()     // Catch: java.lang.Throwable -> L49
            r0.<init>(r6)     // Catch: java.lang.Throwable -> L49
            goto L66
        L63:
            r0 = 0
            goto L66
        L65:
            r0 = r6
        L66:
            if (r0 == 0) goto L6b
            kotlin.ExceptionsKt__ExceptionsKt.addSuppressed(r5, r0)
        L6b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.tooling.ComposeStackTraceKt.tryAttachComposeStackTrace(java.lang.Throwable, kotlin.jvm.functions.Function0):boolean");
    }
}
