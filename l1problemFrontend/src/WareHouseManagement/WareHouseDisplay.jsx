import React, { useState, useEffect } from 'react';
import { Table, DatePicker, Select, Card, Space, Tag, Typography } from 'antd';
import axios from 'axios';
import dayjs from 'dayjs';

const { RangePicker } = DatePicker;
const { Title } = Typography;

function WareHouseDisplay () {
    const [data,setData] = useState([]);
    const [loading, setLoading] = useState(false);
    const [filters,setFilters] = useState({
        from: dayjs().startOf('month').format('YYYY-MM-DD'),
        to: dayjs().format('YYYY-MM-DD'),
        type:'',
        page: 0
    })
    const columns = [
        {
            title: 'ID',
            dataIndex: 'id',
            key: 'id',
        },
        {
            title: 'SKU',
            dataIndex: 'sku',
            key: 'sku',
            render: (text) => <strong>{text}</strong>,
        },
        {
            title: 'Type',
            dataIndex: 'movementType',
            key: 'movementType',
            render: (type) => (
                <Tag color={type === 'IN' ? 'green' : 'volcano'} font-weight="bold">
                    {type}
                </Tag>
            ),
        },
        {
            title: 'Quantity',
            dataIndex: 'quantity',
            key: 'quantity',
        },
        {
            title: 'Date',
            dataIndex: 'timestamp',
            key: 'timestamp',
            render: (ts) => dayjs(ts).format('YYYY-MM-DD HH:mm'),
        },
    ];
    const API_BASE_URL = 'http://localhost:8080/api/movements';
    useEffect(() => {
        const source = axios.CancelToken.source();

        const fetchData = async () => {
            const { from, to, type, page } = filters;
            if (!from || !to) return;

            setLoading(true);
            try {
                const response = await axios.get(API_BASE_URL, {
                    params: {
                        from,
                        to,
                        type: type || undefined,
                        page,
                        size: 10
                    },
                    cancelToken: source.token
                });
                setData(response.data);
            } catch (err) {
                if (axios.isCancel(err)) {
                    console.log('Request canceled');
                } else {
                    console.error("Error fetching warehouse data:", err);
                }
            } finally {
                setLoading(false);
            }
        };

        fetchData();

        return () => source.cancel();
    }, [filters]);

    const handleRangeChange = (dates) => {
        if (dates) {
            setFilters({
                ...filters,
                from: dates[0].format('YYYY-MM-DD'),
                to: dates[1].format('YYYY-MM-DD'),
                page: 0
            });
        }
    };
    return(
       <div style={{ padding: '24px', maxWidth: '1000px', margin: '0 auto' }}>
            <Card>
                <Title level={3}>Inventory Movement Logs</Title>
                
                <Space style={{ marginBottom: 20 }}>
                    <RangePicker 
                        onChange={handleRangeChange} 
                        defaultValue={[dayjs().startOf('month'), dayjs()]}
                    />
                    <Select
                        placeholder="Select Type"
                        allowClear
                        style={{ width: 120 }}
                        onChange={(val) => setFilters({ ...filters, type: val, page: 0 })}
                        defaultValue={"IN"}
                    >
                        <Select.Option value="IN">IN</Select.Option>
                        <Select.Option value="OUT">OUT</Select.Option>
                    </Select>
                </Space>

                <Table
                    columns={columns}
                    dataSource={data}
                    rowKey="id"
                    loading={loading}
                    pagination={{
                        current: filters.page + 1,
                        pageSize: 10,
                        total: (filters.page + (data.length < 10 ? 0 : 1)) * 10 + data.length, 
                        onChange: (page) => setFilters({ ...filters, page: page - 1 }),
                        showSizeChanger: false
                    }}
                />
            </Card>
        </div>

    )
}
export default WareHouseDisplay;
