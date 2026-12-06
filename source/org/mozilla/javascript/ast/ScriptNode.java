package org.mozilla.javascript.ast;

import defpackage.gn4;
import defpackage.lo0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.mozilla.javascript.Node;

/* JADX INFO: compiled from: r8-map-id-c102fe4e0b13921c59f32a79a4b5d7ee3705097c21c6379b36b460a6029600f3 */
/* JADX INFO: loaded from: classes3.dex */
public class ScriptNode extends Scope {
    private List<FunctionNode> EMPTY_LIST;
    private Object compilerData;
    private int endLineno;
    private List<FunctionNode> functions;
    private boolean inStrictMode;
    private boolean[] isConsts;
    private boolean isMethodDefinition;
    private int paramCount;
    private String rawSource;
    private int rawSourceEnd;
    private int rawSourceStart;
    private List<RegExpLiteral> regexps;
    private String sourceName;
    private List<Symbol> symbols;
    private int tempNumber;
    private List<TemplateLiteral> templateLiterals;
    private String[] variableNames;

    public ScriptNode() {
        this.rawSourceStart = -1;
        this.rawSourceEnd = -1;
        this.endLineno = -1;
        this.EMPTY_LIST = Collections.EMPTY_LIST;
        this.symbols = new ArrayList(4);
        this.paramCount = 0;
        this.tempNumber = 0;
        this.top = this;
        this.type = 150;
    }

    public int addFunction(FunctionNode functionNode) {
        if (functionNode == null) {
            AstNode.codeBug();
        }
        List arrayList = this.functions;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.functions = arrayList;
        }
        arrayList.add(functionNode);
        return this.functions.size() - 1;
    }

    public void addRegExp(RegExpLiteral regExpLiteral) {
        if (regExpLiteral == null) {
            AstNode.codeBug();
        }
        List arrayList = this.regexps;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.regexps = arrayList;
        }
        arrayList.add(regExpLiteral);
        regExpLiteral.putIntProp(4, this.regexps.size() - 1);
    }

    public void addSymbol(Symbol symbol) {
        if (this.variableNames != null) {
            AstNode.codeBug();
        }
        if (symbol.getDeclType() == 96) {
            this.paramCount++;
        }
        this.symbols.add(symbol);
    }

    public void addTemplateLiteral(TemplateLiteral templateLiteral) {
        if (templateLiteral == null) {
            AstNode.codeBug();
        }
        List arrayList = this.templateLiterals;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.templateLiterals = arrayList;
        }
        arrayList.add(templateLiteral);
        templateLiteral.putIntProp(27, this.templateLiterals.size() - 1);
    }

    public void flattenSymbolTable(boolean z) {
        if (!z) {
            ArrayList arrayList = new ArrayList();
            if (this.symbolTable != null) {
                for (Symbol symbol : this.symbols) {
                    if (symbol.getContainingTable() == this) {
                        arrayList.add(symbol);
                    }
                }
            }
            this.symbols = arrayList;
        }
        this.variableNames = new String[this.symbols.size()];
        this.isConsts = new boolean[this.symbols.size()];
        for (int i = 0; i < this.symbols.size(); i++) {
            Symbol symbol2 = this.symbols.get(i);
            this.variableNames[i] = symbol2.getName();
            this.isConsts[i] = symbol2.getDeclType() == 168;
            symbol2.setIndex(i);
        }
    }

    public int getBaseLineno() {
        return this.lineno;
    }

    public Object getCompilerData() {
        return this.compilerData;
    }

    public List<Object> getDefaultParams() {
        return null;
    }

    public List<Node[]> getDestructuringRvalues() {
        return null;
    }

    public int getEndLineno() {
        return this.endLineno;
    }

    public int getFunctionCount() {
        List<FunctionNode> list = this.functions;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public FunctionNode getFunctionNode(int i) {
        return this.functions.get(i);
    }

    public List<FunctionNode> getFunctions() {
        List<FunctionNode> list = this.functions;
        return list == null ? this.EMPTY_LIST : list;
    }

    public int getIndexForNameNode(Node node) {
        if (this.variableNames == null) {
            AstNode.codeBug();
        }
        Scope scope = node.getScope();
        Symbol symbol = (scope == null || !(node instanceof Name)) ? null : scope.getSymbol(((Name) node).getIdentifier());
        if (symbol == null) {
            return -1;
        }
        return symbol.getIndex();
    }

    public String getNextTempName() {
        int i = this.tempNumber;
        this.tempNumber = i + 1;
        return gn4.l(i, "$");
    }

    public boolean[] getParamAndVarConst() {
        if (this.variableNames == null) {
            AstNode.codeBug();
        }
        return this.isConsts;
    }

    public int getParamAndVarCount() {
        if (this.variableNames == null) {
            AstNode.codeBug();
        }
        return this.symbols.size();
    }

    public String[] getParamAndVarNames() {
        if (this.variableNames == null) {
            AstNode.codeBug();
        }
        return this.variableNames;
    }

    public int getParamCount() {
        return this.paramCount;
    }

    public String getParamOrVarName(int i) {
        if (this.variableNames == null) {
            AstNode.codeBug();
        }
        return this.variableNames[i];
    }

    public String getRawSource() {
        return this.rawSource;
    }

    public int getRawSourceEnd() {
        return this.rawSourceEnd;
    }

    public int getRawSourceStart() {
        return this.rawSourceStart;
    }

    public int getRegexpCount() {
        List<RegExpLiteral> list = this.regexps;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public String getRegexpFlags(int i) {
        return this.regexps.get(i).getFlags();
    }

    public String getRegexpString(int i) {
        return this.regexps.get(i).getValue();
    }

    public String getSourceName() {
        return this.sourceName;
    }

    public List<Symbol> getSymbols() {
        return this.symbols;
    }

    public int getTemplateLiteralCount() {
        List<TemplateLiteral> list = this.templateLiterals;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<TemplateCharacters> getTemplateLiteralStrings(int i) {
        return this.templateLiterals.get(i).getTemplateStrings();
    }

    public boolean hasRestParameter() {
        return false;
    }

    public boolean isInStrictMode() {
        return this.inStrictMode;
    }

    public boolean isMethodDefinition() {
        return this.isMethodDefinition;
    }

    public void putDestructuringRvalues(Node node, Node node2) {
    }

    public void setBaseLineno(int i) {
        if (i < 0 || this.lineno >= 0) {
            AstNode.codeBug();
        }
        this.lineno = i;
    }

    public void setCompilerData(Object obj) {
        assertNotNull(obj);
        if (this.compilerData == null) {
            this.compilerData = obj;
        } else {
            lo0.i();
        }
    }

    public void setEndLineno(int i) {
        if (i < 0 || this.endLineno >= 0) {
            AstNode.codeBug();
        }
        this.endLineno = i;
    }

    public void setInStrictMode(boolean z) {
        this.inStrictMode = z;
    }

    public void setMethodDefinition(boolean z) {
        this.isMethodDefinition = z;
    }

    public void setRawSource(String str) {
        this.rawSource = str;
    }

    public void setRawSourceBounds(int i, int i2) {
        this.rawSourceStart = i;
        this.rawSourceEnd = i2;
    }

    public void setRawSourceEnd(int i) {
        this.rawSourceEnd = i;
    }

    public void setRawSourceStart(int i) {
        this.rawSourceStart = i;
    }

    public void setSourceName(String str) {
        this.sourceName = str;
    }

    public void setSymbols(List<Symbol> list) {
        this.symbols = list;
    }

    @Override // org.mozilla.javascript.ast.Scope, org.mozilla.javascript.ast.Jump, org.mozilla.javascript.ast.AstNode
    public void visit(NodeVisitor nodeVisitor) {
        if (nodeVisitor.visit(this)) {
            Iterator<Node> it = iterator();
            while (it.hasNext()) {
                ((AstNode) it.next()).visit(nodeVisitor);
            }
        }
    }

    public ScriptNode(int i) {
        super(i);
        this.rawSourceStart = -1;
        this.rawSourceEnd = -1;
        this.endLineno = -1;
        this.EMPTY_LIST = Collections.EMPTY_LIST;
        this.symbols = new ArrayList(4);
        this.paramCount = 0;
        this.tempNumber = 0;
        this.top = this;
        this.type = 150;
    }
}
