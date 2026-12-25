package kotlin.io.path;

import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.List;
import kotlin.collections.ArrayDeque;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DirectoryEntriesReader extends SimpleFileVisitor {
    private PathNode directoryNode;
    private ArrayDeque entries = new ArrayDeque();
    public final boolean followLinks;

    public DirectoryEntriesReader(boolean z) {
        this.followLinks = z;
    }

    public final boolean getFollowLinks() {
        return this.followLinks;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public FileVisitResult preVisitDirectory(Path path, BasicFileAttributes basicFileAttributes) {
        this.entries.addLast(new PathNode(path, basicFileAttributes.fileKey(), this.directoryNode));
        return super.preVisitDirectory((DirectoryEntriesReader) path, basicFileAttributes);
    }

    public final List<PathNode> readEntries(PathNode pathNode) throws IOException {
        this.directoryNode = pathNode;
        Files.walkFileTree(pathNode.getPath(), LinkFollowing.INSTANCE.toVisitOptions(this.followLinks), 1, this);
        this.entries.removeFirst();
        ArrayDeque arrayDeque = this.entries;
        this.entries = new ArrayDeque();
        return arrayDeque;
    }

    @Override // java.nio.file.SimpleFileVisitor, java.nio.file.FileVisitor
    public FileVisitResult visitFile(Path path, BasicFileAttributes basicFileAttributes) {
        this.entries.addLast(new PathNode(path, null, this.directoryNode));
        return super.visitFile((DirectoryEntriesReader) path, basicFileAttributes);
    }
}
