package kotlin.io;

import androidx.compose.foundation.content.TransferableContent$Source$$ExternalSyntheticOutline0;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.AbstractIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FileTreeWalk implements Sequence {
    private final FileWalkDirection direction;
    public final int maxDepth;
    private final Function1 onEnter;
    private final Function2 onFail;
    private final Function1 onLeave;
    private final File start;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class DirectoryState extends WalkState {
        public DirectoryState(File file) {
            super(file);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FileTreeWalkIterator extends AbstractIterator {
        private final ArrayDeque<WalkState> state;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class BottomUpDirectoryState extends DirectoryState {
            public boolean failed;
            public int fileIndex;
            private File[] fileList;
            public boolean rootVisited;

            public BottomUpDirectoryState(File file) {
                super(file);
            }

            /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
            @Override // kotlin.io.FileTreeWalk.WalkState
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.io.File step() {
                /*
                    r7 = this;
                    boolean r0 = r7.failed
                    r1 = 0
                    r2 = 1
                    kotlin.io.FileTreeWalk$FileTreeWalkIterator r3 = kotlin.io.FileTreeWalk.FileTreeWalkIterator.this
                    if (r0 != 0) goto L4b
                    java.io.File[] r0 = r7.fileList
                    if (r0 != 0) goto L4b
                    kotlin.io.FileTreeWalk r0 = kotlin.io.FileTreeWalk.this
                    kotlin.jvm.functions.Function1 r0 = kotlin.io.FileTreeWalk.access$getOnEnter$p(r0)
                    if (r0 == 0) goto L25
                    java.io.File r4 = r7.getRoot()
                    java.lang.Object r0 = r0.invoke(r4)
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto L25
                    goto L7a
                L25:
                    java.io.File r0 = r7.getRoot()
                    java.io.File[] r0 = r0.listFiles()
                    r7.fileList = r0
                    if (r0 != 0) goto L4b
                    kotlin.io.FileTreeWalk r0 = kotlin.io.FileTreeWalk.this
                    kotlin.jvm.functions.Function2 r0 = kotlin.io.FileTreeWalk.access$getOnFail$p(r0)
                    if (r0 == 0) goto L49
                    java.io.File r4 = r7.getRoot()
                    kotlin.io.AccessDeniedException r5 = new kotlin.io.AccessDeniedException
                    java.io.File r6 = r7.getRoot()
                    r5.<init>(r6)
                    r0.invoke(r4, r5)
                L49:
                    r7.failed = r2
                L4b:
                    java.io.File[] r0 = r7.fileList
                    if (r0 == 0) goto L60
                    int r4 = r7.fileIndex
                    int r5 = r0.length
                    if (r4 >= r5) goto L60
                    r0.getClass()
                    int r1 = r7.fileIndex
                    int r2 = r1 + 1
                    r7.fileIndex = r2
                    r7 = r0[r1]
                    return r7
                L60:
                    boolean r0 = r7.rootVisited
                    if (r0 != 0) goto L6b
                    r7.rootVisited = r2
                    java.io.File r7 = r7.getRoot()
                    return r7
                L6b:
                    kotlin.io.FileTreeWalk r0 = kotlin.io.FileTreeWalk.this
                    kotlin.jvm.functions.Function1 r0 = kotlin.io.FileTreeWalk.access$getOnLeave$p(r0)
                    if (r0 == 0) goto L7a
                    java.io.File r7 = r7.getRoot()
                    r0.invoke(r7)
                L7a:
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlin.io.FileTreeWalk.FileTreeWalkIterator.BottomUpDirectoryState.step():java.io.File");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class SingleFileState extends WalkState {
            public boolean visited;

            public SingleFileState(FileTreeWalkIterator fileTreeWalkIterator, File file) {
                super(file);
            }

            @Override // kotlin.io.FileTreeWalk.WalkState
            public File step() {
                if (this.visited) {
                    return null;
                }
                this.visited = true;
                return getRoot();
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class TopDownDirectoryState extends DirectoryState {
            public int fileIndex;
            private File[] fileList;
            public boolean rootVisited;

            public TopDownDirectoryState(File file) {
                super(file);
            }

            @Override // kotlin.io.FileTreeWalk.WalkState
            public File step() {
                Function2 function2;
                boolean z = this.rootVisited;
                FileTreeWalkIterator fileTreeWalkIterator = FileTreeWalkIterator.this;
                if (z) {
                    File[] fileArr = this.fileList;
                    if (fileArr == null || this.fileIndex < fileArr.length) {
                        if (fileArr == null) {
                            File[] fileArrListFiles = getRoot().listFiles();
                            this.fileList = fileArrListFiles;
                            if (fileArrListFiles == null && (function2 = FileTreeWalk.this.onFail) != null) {
                                function2.invoke(getRoot(), new AccessDeniedException(getRoot()));
                            }
                            File[] fileArr2 = this.fileList;
                            if (fileArr2 == null || fileArr2.length == 0) {
                                Function1 function1 = FileTreeWalk.this.onLeave;
                                if (function1 != null) {
                                    function1.invoke(getRoot());
                                }
                            }
                        }
                        File[] fileArr3 = this.fileList;
                        fileArr3.getClass();
                        int i = this.fileIndex;
                        this.fileIndex = i + 1;
                        return fileArr3[i];
                    }
                    Function1 function12 = FileTreeWalk.this.onLeave;
                    if (function12 != null) {
                        function12.invoke(getRoot());
                        return null;
                    }
                } else {
                    Function1 function13 = FileTreeWalk.this.onEnter;
                    if (function13 == null || ((Boolean) function13.invoke(getRoot())).booleanValue()) {
                        this.rootVisited = true;
                        return getRoot();
                    }
                }
                return null;
            }
        }

        public FileTreeWalkIterator() {
            ArrayDeque<WalkState> arrayDeque = new ArrayDeque<>();
            this.state = arrayDeque;
            if (FileTreeWalk.this.start.isDirectory()) {
                arrayDeque.push(directoryState(FileTreeWalk.this.start));
            } else if (FileTreeWalk.this.start.isFile()) {
                arrayDeque.push(new SingleFileState(this, FileTreeWalk.this.start));
            } else {
                super.state = 2;
            }
        }

        @Override // kotlin.collections.AbstractIterator
        public final void computeNext() {
            Object obj;
            File fileStep;
            while (true) {
                WalkState walkStatePeek = this.state.peek();
                if (walkStatePeek == null) {
                    obj = null;
                    break;
                }
                fileStep = walkStatePeek.step();
                if (fileStep == null) {
                    this.state.pop();
                } else if (fileStep.equals(walkStatePeek.getRoot()) || !fileStep.isDirectory() || this.state.size() >= FileTreeWalk.this.maxDepth) {
                    break;
                } else {
                    this.state.push(directoryState(fileStep));
                }
            }
            obj = fileStep;
            if (obj != null) {
                setNext(obj);
            } else {
                super.state = 2;
            }
        }

        public final DirectoryState directoryState(File file) {
            int iOrdinal = FileTreeWalk.this.direction.ordinal();
            if (iOrdinal == 0) {
                return new TopDownDirectoryState(file);
            }
            if (iOrdinal == 1) {
                return new BottomUpDirectoryState(file);
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class WalkState {
        private final File root;

        public WalkState(File file) {
            this.root = file;
        }

        public final File getRoot() {
            return this.root;
        }

        public abstract File step();
    }

    public FileTreeWalk(File file, FileWalkDirection fileWalkDirection, Function1 function1, Function1 function12, Function2 function2, int i) {
        this.start = file;
        this.direction = fileWalkDirection;
        this.onEnter = function1;
        this.onLeave = function12;
        this.onFail = function2;
        this.maxDepth = i;
    }

    @Override // kotlin.sequences.Sequence
    public Iterator<File> iterator() {
        return new FileTreeWalkIterator();
    }

    public final FileTreeWalk maxDepth(int i) {
        if (i > 0) {
            return new FileTreeWalk(this.start, this.direction, this.onEnter, this.onLeave, this.onFail, i);
        }
        Path$$ExternalSyntheticBUOutline0.m(TransferableContent$Source$$ExternalSyntheticOutline0.m("depth must be positive, but was ", i, '.'));
        return null;
    }

    public final FileTreeWalk onEnter(Function1 function1) {
        return new FileTreeWalk(this.start, this.direction, function1, this.onLeave, this.onFail, this.maxDepth);
    }

    public final FileTreeWalk onFail(Function2 function2) {
        return new FileTreeWalk(this.start, this.direction, this.onEnter, this.onLeave, function2, this.maxDepth);
    }

    public final FileTreeWalk onLeave(Function1 function1) {
        return new FileTreeWalk(this.start, this.direction, this.onEnter, function1, this.onFail, this.maxDepth);
    }

    public FileTreeWalk(File file, FileWalkDirection fileWalkDirection) {
        this(file, fileWalkDirection, null, null, null, Integer.MAX_VALUE);
    }
}
