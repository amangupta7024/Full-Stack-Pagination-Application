
import React, { useEffect, useState } from 'react'
import axios from 'axios';
import './ProductTable.css';


const ProductTable = () => {

  const [products, setProducts] = useState([])  ;
  const [pageNumber, setPageNumber] = useState(0);
  const [pageSize, setPageSize] = useState(10);
  const [rowCount, setRowCount] = useState(0);
  const pageSizeOptions = [5, 10, 20, 50];

  useEffect (() => {
        axios.get("http://localhost:8082/getProducts", {
            params: {
                page: page,
                size: size
            }
        }).then(response => {
            setProducts(response.data.content || []);
            setRowCount(response.data.totalElements || 0);
        });
  }, [pageNumber, pageSize]);

  const totalPage = Math.ceil(rowCount / pageSize);

  return (
    <div className='product-table-container'> 
        <div className='product-table-header'> 
            <h2 style={{margin: 0}}> Product Table </h2>

            <div className='product-table-controls'> 

                <label htmlFor='pageSizeSelect'> Rows: </label>
                <select
                id="pageSizeSelect"
                value={pageSize}
                onChange={e => {
                    setPageSize(Number(e.target.value));
                    setPageNumber(0);
                }}
                >
                    {pageSizeOptions.map(size => (
                        <option key={size} value={size}>
                            {size}
                        </option>
                    ))}
                </select>

                <button
                onClick={() => setPageNumber(page => Math.max( page -1, 0))}
                disabled={pageNumber === 0}
                >
                    Previous
                </button>

                <button
                onClick={() => setPageNumber(page => Math.min( page + 1, totalPage - 1))}
                disabled={pageNumber === totalPage - 1}
                >
                    Next
                </button>
                <span> Page {pageNumber + 1} of {totalPage == 0 ?  1 : totalPage} </span>
            </div>
        </div>

        <table className='product-table-table'>
            <thead>
                <tr>
                    <th> ID </th>
                    <th> Name </th>
                    <th> Price </th>
                </tr>
            </thead>
            <tbody>
                {products.length === 0 ? (
                    <tr>
                        <td colSpan="3"> No Products Found </td>
                        </tr>) : (
                            products.map(product => (
                                <tr key={product.id}>
                                    <td> {product.id} </td>
                                    <td> {product.name} </td>
                                    <td> {product.price} </td>
                                </tr>
                            ))
                        ) }
            </tbody>
        </table>
    </div>
  )
}

export default ProductTable