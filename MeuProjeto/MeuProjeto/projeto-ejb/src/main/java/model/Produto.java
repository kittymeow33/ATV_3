package model;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

@Entity
@Table(name = "PRODUTO")
@NamedQueries({
    @NamedQuery(name = "Produto.findAll", query = "SELECT p FROM Produto p")
})
public class Produto implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @Column(name = "COD_PRODUTO")
    private Integer codigo;

    @Column(name = "QUANTIDADE")
    private Integer quantidade;

    public Produto() {
    }

    public Produto(Integer codigo) {
        this.codigo = codigo;
    }

    // Getters e Setters (Importante adicionar para o JPA funcionar)
    public Integer getCodigo() { return codigo; }
    public void setCodigo(Integer codigo) { this.codigo = codigo; }

    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (codigo != null ? codigo.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || !(object instanceof Produto)) {
            return false;
        }
        Produto other = (Produto) object;
        return (this.codigo != null && this.codigo.equals(other.codigo));
    }

    @Override
    public String toString() {
        return "model.Produto[ codigo=" + codigo + " ]";
    }
}