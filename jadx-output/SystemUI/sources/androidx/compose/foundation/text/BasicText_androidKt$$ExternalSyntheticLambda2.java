package androidx.compose.foundation.text;

import android.os.Trace;
import androidx.compose.runtime.snapshots.MutableSnapshot;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.ParagraphIntrinsics;
import androidx.compose.ui.text.ParagraphIntrinsicsKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.TextStyleKt;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class BasicText_androidKt$$ExternalSyntheticLambda2 implements Runnable {
    public /* synthetic */ TextStyle f$0;
    public /* synthetic */ LayoutDirection f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ Density f$3;
    public /* synthetic */ FontFamily.Resolver f$4;

    @Override // java.lang.Runnable
    public final void run() {
        TextStyle textStyle = this.f$0;
        LayoutDirection layoutDirection = this.f$1;
        String str = this.f$2;
        Density density = this.f$3;
        FontFamily.Resolver resolver = this.f$4;
        Trace.beginSection("BackgroundTextMeasurement");
        try {
            MutableSnapshot mutableSnapshotTakeMutableSnapshot = Snapshot.Companion.takeMutableSnapshot(null, null);
            try {
                Snapshot snapshotMakeCurrent = mutableSnapshotTakeMutableSnapshot.makeCurrent();
                try {
                    ParagraphIntrinsics ParagraphIntrinsics = ParagraphIntrinsicsKt.ParagraphIntrinsics(str, TextStyleKt.resolveDefaults(textStyle, layoutDirection), (List<? extends AnnotatedString.Range>) CollectionsKt__CollectionsKt.emptyList(), density, resolver, (List<AnnotatedString.Range>) CollectionsKt__CollectionsKt.emptyList());
                    ParagraphIntrinsics.getMaxIntrinsicWidth();
                    ParagraphIntrinsics.getMinIntrinsicWidth();
                    mutableSnapshotTakeMutableSnapshot.apply().check();
                } finally {
                    mutableSnapshotTakeMutableSnapshot.restoreCurrent(snapshotMakeCurrent);
                }
            } finally {
            }
        } finally {
            Trace.endSection();
        }
    }
}
