package androidx.compose.foundation.text;

import android.os.Trace;
import androidx.compose.runtime.snapshots.MutableSnapshot;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraphIntrinsics;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicText_androidKt$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ TextStyle f$0;
    public /* synthetic */ LayoutDirection f$1;
    public /* synthetic */ List f$2;
    public /* synthetic */ AnnotatedString f$3;
    public /* synthetic */ Density f$4;
    public /* synthetic */ FontFamily.Resolver f$5;

    @Override // java.lang.Runnable
    public final void run() {
        TextStyle textStyle = this.f$0;
        LayoutDirection layoutDirection = this.f$1;
        List listEmptyList = this.f$2;
        AnnotatedString annotatedString = this.f$3;
        Density density = this.f$4;
        FontFamily.Resolver resolver = this.f$5;
        Trace.beginSection("BackgroundTextMeasurement");
        try {
            MutableSnapshot mutableSnapshotTakeMutableSnapshot = Snapshot.Companion.takeMutableSnapshot(null, null);
            try {
                Snapshot snapshotMakeCurrent = mutableSnapshotTakeMutableSnapshot.makeCurrent();
                try {
                    TextStyle textStyleResolveDefaults = TextStyleKt.resolveDefaults(textStyle, layoutDirection);
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    MultiParagraphIntrinsics multiParagraphIntrinsics = new MultiParagraphIntrinsics(annotatedString, textStyleResolveDefaults, (List<AnnotatedString.Range>) listEmptyList, density, resolver);
                    multiParagraphIntrinsics.getMaxIntrinsicWidth();
                    multiParagraphIntrinsics.getMinIntrinsicWidth();
                    mutableSnapshotTakeMutableSnapshot.restoreCurrent(snapshotMakeCurrent);
                    mutableSnapshotTakeMutableSnapshot.apply().check();
                } catch (Throwable th) {
                    mutableSnapshotTakeMutableSnapshot.restoreCurrent(snapshotMakeCurrent);
                    throw th;
                }
            } finally {
            }
        } finally {
            Trace.endSection();
        }
    }
}
